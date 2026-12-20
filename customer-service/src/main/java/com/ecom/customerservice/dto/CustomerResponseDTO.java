package com.ecom.customerservice.dto;


import com.ecom.customerservice.entity.Address;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponseDTO {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private Address address;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
