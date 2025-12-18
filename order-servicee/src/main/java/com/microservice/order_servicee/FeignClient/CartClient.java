package com.microservice.order_servicee.FeignClient;

import com.microservice.order_servicee.Dto.CartDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "cart-service")
public interface CartClient{

    @PostMapping("/add")
    CartDto addToCart(@RequestBody CartDto dto);
    @GetMapping("/user/{userId}")
    List<CartDto> getCartItems(@PathVariable Long userId);


    @DeleteMapping("/clear/{userId}")
    void clearCart(@PathVariable Long userId);
}
