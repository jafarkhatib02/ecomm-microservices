package com.ecom.customerservice.service;

import com.ecom.customerservice.dto.CustomerRequestDTO;
import com.ecom.customerservice.dto.CustomerResponseDTO;
import com.ecom.customerservice.entity.Customer;
import com.ecom.customerservice.exception.CustomerAlreadyExistsWithEmailException;
import com.ecom.customerservice.exception.CustomerNotFoundException;
import com.ecom.customerservice.mapper.CustomerMapper;
import com.ecom.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequest) {
        Boolean existsByEmail = customerRepository.existsByEmail(customerRequest.getEmail());
        if (existsByEmail) throw new CustomerAlreadyExistsWithEmailException(customerRequest.getEmail());

        Customer customer = CustomerMapper.toModel(customerRequest);
        Customer createdCustomer = customerRepository.save(customer);
        return CustomerMapper.toResponse(createdCustomer);
    }

    public CustomerResponseDTO getCustomerById(String id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
        return CustomerMapper.toResponse(customer);
    }

    public CustomerResponseDTO updateCustomer(String id, CustomerRequestDTO customerRequest) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));

        Boolean existsByEmail = customerRepository.existsByEmailAndIdNot(customerRequest.getEmail(), id);
        if (existsByEmail) throw new CustomerAlreadyExistsWithEmailException(customerRequest.getEmail());

        customer.setFirstName(customerRequest.getFirstName());
        customer.setLastName(customerRequest.getLastName());
        customer.setEmail(customerRequest.getEmail());
        customer.setAddress(customerRequest.getAddress());

        Customer updatedCustomer = customerRepository.save(customer);
        return CustomerMapper.toResponse(updatedCustomer);
    }

    public Boolean checkCustomerExists(String id) {
        return customerRepository.existsById(id);
    }

    public List<CustomerResponseDTO> getAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream().map(CustomerMapper::toResponse).toList();
    }

    public void deleteCustomer(String id) {
        if(!checkCustomerExists(id)) throw new CustomerNotFoundException(id);

        customerRepository.deleteById(id);
    }
}
