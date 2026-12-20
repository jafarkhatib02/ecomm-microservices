package com.ecom.orderservice.client;

import com.ecom.orderservice.model.PurchaseRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(
        name = "product-service",
        url = "${services.product.url}"
)
public interface ProductFeignClient {

    @PostMapping("/purchase")
    Object purchaseProducts(@RequestBody List<PurchaseRequest> purchaseRequests);

}
