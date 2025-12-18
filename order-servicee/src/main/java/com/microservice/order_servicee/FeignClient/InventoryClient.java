package com.microservice.order_servicee.FeignClient;

import com.microservice.order_servicee.Dto.InventoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "inventory-service", url = "http://localhost:9004")
public interface InventoryClient {

    @GetMapping("/inventory/product/{productId}")
    InventoryDto getStockByProductId(@PathVariable Long productId);

    @PutMapping("/inventory/reduce/{productId}/{qty}")
    void reduceStock(@PathVariable Long productId,
                     @PathVariable int qty);
}

