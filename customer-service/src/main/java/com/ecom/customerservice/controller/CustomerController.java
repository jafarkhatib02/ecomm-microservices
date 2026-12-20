package com.ecom.customerservice.controller;

import com.ecom.customerservice.dto.CustomerRequestDTO;
import com.ecom.customerservice.dto.CustomerResponseDTO;
import com.ecom.customerservice.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerResponseDTO> createCustomer(
            @RequestBody @Valid CustomerRequestDTO customerRequest
    ) {
        CustomerResponseDTO customerResponse = customerService.createCustomer(customerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> getCustomer(
            @PathVariable String id
    )  {
        CustomerResponseDTO customerResponse = customerService.getCustomerById(id);
        return ResponseEntity.ok(customerResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> updateCustomer(
            @PathVariable String id,
            @RequestBody @Valid CustomerRequestDTO customerRequestDTO) {
        CustomerResponseDTO customerResponse = customerService.updateCustomer(id, customerRequestDTO);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(customerResponse);
    }

    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> checkCustomerExists(@PathVariable String id) {
        return ResponseEntity.ok(customerService.checkCustomerExists(id));
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers() {
        List<CustomerResponseDTO> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(customers);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.accepted().build();
    }


}
