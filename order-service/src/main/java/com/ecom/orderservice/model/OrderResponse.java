package com.ecom.orderservice.model;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record OrderResponse(
        Integer id,
        OrderState state,
        BigDecimal amount,
        PaymentMethod paymentMethod,
        String customerId
) {
}
