package com.ecom.productservice.mapping;

import com.ecom.productservice.dto.ProductRequestDTO;
import com.ecom.productservice.dto.ProductResponseDTO;
import com.ecom.productservice.entity.Category;
import com.ecom.productservice.entity.Product;
import com.ecom.productservice.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapping {

    private final CategoryService categoryService;

    public Product toEntity(ProductRequestDTO productRequest) {
        return Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .availableQuantity(productRequest.getAvailableQuantity())
                .price(productRequest.getPrice())
                .category(categoryService.getCategoryById(productRequest.getCategoryId()))
                .build();
    }

    public ProductResponseDTO toResponse(Product product) {
        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .availableQuantity(product.getAvailableQuantity())
                .price(product.getPrice())
                .categoryName(product.getCategory().getName())
                .build();
    }
}
