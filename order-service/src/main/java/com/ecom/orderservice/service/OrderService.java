package com.ecom.orderservice.service;

import com.ecom.orderservice.client.CustomerFeignClient;
import com.ecom.orderservice.client.ProductFeignClient;
import com.ecom.orderservice.exception.OrderNotFoundException;
import com.ecom.orderservice.mapper.OrderMapper;
import com.ecom.orderservice.model.Order;
import com.ecom.orderservice.model.OrderRequest;
import com.ecom.orderservice.model.OrderResponse;
import com.ecom.orderservice.model.OrderState;
import com.ecom.orderservice.repository.OrderRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerFeignClient customerFeignClient;
    private final ProductFeignClient productFeignClient;
    private final KafkaTemplate<String, Map<String, String>> kafkaTemplate;
    private final String ORDER_CREATED_TOPIC = "order-created";

    public OrderResponse createOrder(OrderRequest orderRequest) {
        // 1. Validate Customer
        if (!customerFeignClient.validateCustomer(orderRequest.customerId())) {
            throw new RuntimeException("Customer not exists with id: " + orderRequest.customerId());
        }
        log.info("Customer validated successfully. Customer Id: {}", orderRequest.customerId());

        // 2. Validate Product and Quantities
        try {
            productFeignClient.purchaseProducts(orderRequest.products());
        } catch (FeignException.BadRequest ex) {
            log.error("Error while making purchase. {}", ex.getMessage());
            throw new RuntimeException("Error while making purchase. " + ex.getMessage());
        }
        // 3. Create Order with PENDING state
        Order order = OrderMapper.toModel(orderRequest);
        Order createdOrder = orderRepository.save(order);

        log.info("Order created with PENDING state. OrderId: {}", createdOrder.getId());

        // 4. Send kafka event so that payment service can do it's work.

        Map<String, String> orderCreatedEvent = new HashMap<>();
        orderCreatedEvent.put("orderId", createdOrder.getId().toString());
        orderCreatedEvent.put("customerId", createdOrder.getCustomerId());
        orderCreatedEvent.put("amount", createdOrder.getAmount().toString());
        orderCreatedEvent.put("paymentMethod", createdOrder.getPaymentMethod().toString());
        kafkaTemplate.send(
                ORDER_CREATED_TOPIC,
                createdOrder.getId().toString(),
                orderCreatedEvent
        );

        log.info("Order Created event published to kafka. {}", orderCreatedEvent);

        // 5. Return that your order creation is in progress.
        // i.e. Return pending state order.
        return OrderMapper.toResponse(orderRepository.save(createdOrder));
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream().map(OrderMapper::toResponse).toList();
    }

    public OrderResponse getOrderById(Integer id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id.toString()));
        return OrderMapper.toResponse(order);
    }

    // FYI: Here @Transactional helps to update the order state, without transaction the orderToUpdate context is being detached after
    // fetching the data using find, and then if we are updating the state, it's not being tracked by hibernate.
    @Transactional
    public void updateOrderState(String orderId, String eventType, String message) {
        Order orderToUpdate = orderRepository.findById(Integer.valueOf(orderId)).orElseThrow(() -> new OrderNotFoundException(orderId));

        if(orderToUpdate.getState().equals(OrderState.COMPLETED) ||
        orderToUpdate.getState().equals(OrderState.FAILED)) {
            log.warn("Unable to update order state. Order is in {} state.", orderToUpdate.getState());
        } else if(eventType.equals("FAILED")) {
            orderToUpdate.setState(OrderState.FAILED);
            log.warn("An Order Creation has failed. Failure Reason: {}, OrderId: {}", message, orderId);
        }
        else {
            orderToUpdate.setState(OrderState.COMPLETED);
            log.warn("Order Creation Completed. Message: {}, OrderId: {}", message, orderId);
        }

    }
}
