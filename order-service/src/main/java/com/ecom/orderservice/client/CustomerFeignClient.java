package com.ecom.orderservice.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "customer-service",
        url = "${services.customer.url}"
)
public interface CustomerFeignClient {

    @GetMapping("/exists/{id}")
    Boolean validateCustomer(@PathVariable String id);

}
