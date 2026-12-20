package com.ecom.orderservice.mapper;

import com.ecom.orderservice.model.Order;
import com.ecom.orderservice.model.OrderRequest;
import com.ecom.orderservice.model.OrderResponse;
import com.ecom.orderservice.model.OrderState;

public class OrderMapper {

    public static Order toModel(OrderRequest request) {
        return Order.builder()
                .amount(request.amount())
                .paymentMethod(request.paymentMethod())
                .customerId(request.customerId())
                .products(request.products())
                .state(OrderState.PENDING)
                .build();
    }

    public static OrderResponse toResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .state(order.getState())
                .amount(order.getAmount())
                .paymentMethod(order.getPaymentMethod())
                .customerId(order.getCustomerId())
                .build();
    }
}
