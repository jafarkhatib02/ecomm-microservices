package com.ecom.orderservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class PurchaseRequest {

    @Id
    @GeneratedValue
    private String id;
    @NotNull(message = "Product is required")
    private Integer productId;
    @Min(value = 1, message = "At least 1 quantity is required")
    private int quantity;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
}

