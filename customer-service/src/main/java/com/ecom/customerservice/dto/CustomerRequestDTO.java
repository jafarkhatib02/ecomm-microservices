package com.ecom.customerservice.dto;

import com.ecom.customerservice.entity.Address;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequestDTO {

    @NotEmpty(message = "First name is required")
    private String firstName;
    private String lastName;
    @Email(message = "Invalid Email")
    private String email;
    private Address address;
}
