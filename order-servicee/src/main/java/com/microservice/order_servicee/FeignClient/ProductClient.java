package com.microservice.order_servicee.FeignClient;

import com.microservice.order_servicee.Dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service", url = "http://localhost:9001")
public interface ProductClient {

    @GetMapping("/products/getById/{id}")
    ProductDto getProdById(@PathVariable("id") Long id);
}
