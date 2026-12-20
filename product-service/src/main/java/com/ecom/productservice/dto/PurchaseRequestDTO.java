package com.ecom.productservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PurchaseRequestDTO {

    @NotNull(message = "Product is required")
    private Integer productId;
    @Min(value = 1, message = "At least 1 quantity is required")
    private int quantity;
}
