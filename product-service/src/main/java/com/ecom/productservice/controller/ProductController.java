package com.ecom.productservice.controller;

import com.ecom.productservice.dto.ProductRequestDTO;
import com.ecom.productservice.dto.ProductResponseDTO;
import com.ecom.productservice.dto.PurchaseRequestDTO;
import com.ecom.productservice.dto.PurchaseResponseDTO;
import com.ecom.productservice.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {


    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(
            @RequestBody @Valid ProductRequestDTO productRequest
    ) {
        ProductResponseDTO createdProduct = productService.createProduct(productRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        List<ProductResponseDTO> allProducts = productService.getAllProducts();

        return ResponseEntity.ok(allProducts);
    }

    // Get Product By id
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getById(@PathVariable Integer id){
        ProductResponseDTO product = productService.getById(id);
        return ResponseEntity.ok(product);
    }

    // Purchase product
    @PostMapping("/purchase")
    public ResponseEntity<List<PurchaseResponseDTO>> purchaseProducts(
            @RequestBody @Valid List<PurchaseRequestDTO> purchaseRequestList
    ) {
        List<PurchaseResponseDTO> purchaseResponseList = productService.purchaseProduct(purchaseRequestList);
        return ResponseEntity.ok(purchaseResponseList);
    }
}
