package com.ecom.orderservice.consumer;

import com.ecom.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final OrderService orderService;

    @KafkaListener(
            topics = "payment-initiated-topic",
            groupId = "order-consumer-group"
    )
    public void consumePaymentInitiatedEvent(Map<String, String> map) {
        String eventType = map.get("eventType");
        String orderId = map.get("orderId");
        String message = map.get("message");

        log.info("Consuming Payment Initiated Topic. OrderId: {}", orderId);

        orderService.updateOrderState(orderId, eventType, message);
    }

}
