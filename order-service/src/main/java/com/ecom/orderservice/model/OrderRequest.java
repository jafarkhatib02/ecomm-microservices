package com.ecom.orderservice.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public record OrderRequest (
        @Positive(message = "Order amount should be positive")
        BigDecimal amount,
        @NotNull(message = "Invalid payment method")
        PaymentMethod paymentMethod,
        @NotEmpty(message = "Customer id is required")
        String customerId,
        @NotNull(message = "At least one product is required")
        List<PurchaseRequest> products
){}


