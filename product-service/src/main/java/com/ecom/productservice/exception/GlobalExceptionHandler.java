package com.ecom.productservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PurchaseProductException.class)
    public ResponseEntity<String> handlePurchaseProductException(
            PurchaseProductException ex
    ){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception ex) {
        log.error("Error occurred: {}", ex.getMessage());
        return ResponseEntity.internalServerError().body("Something went wrong, " + ex.getMessage());
    }
}
