package com.ecom.customerservice.mapper;


import com.ecom.customerservice.dto.CustomerRequestDTO;
import com.ecom.customerservice.dto.CustomerResponseDTO;
import com.ecom.customerservice.entity.Customer;

public class CustomerMapper {


    public static Customer toModel(CustomerRequestDTO customerRequest) {
        return Customer.builder()
                .firstName(customerRequest.getFirstName())
                .lastName(customerRequest.getLastName())
                .email(customerRequest.getEmail())
                .address(customerRequest.getAddress())
                .build();
    }

    public static CustomerResponseDTO toResponse(Customer customer) {
        return CustomerResponseDTO.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .address(customer.getAddress())
                .createdAt(customer.getCreatedAt())
                .updatedAt(customer.getUpdatedAt())
                .build();
    }
}
