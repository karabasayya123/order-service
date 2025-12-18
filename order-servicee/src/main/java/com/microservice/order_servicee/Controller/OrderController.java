package com.microservice.order_servicee.Controller;

import com.microservice.order_servicee.Dto.OrderDto;
import com.microservice.order_servicee.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping("/placeOrder")
    public OrderDto placeOrder(@RequestBody OrderDto dto) {
        return service.placeOrder(dto);
    }

    @GetMapping("/getOrder/{id}")
    public OrderDto getOrder(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    @GetMapping("/getAllOrders")
    public List<OrderDto> getAllOrders() {
        return service.getAllOrders();
    }

    @PostMapping("/checkout/{userId}")
    public ResponseEntity<List<OrderDto>> checkout(@PathVariable Long userId){
        List<OrderDto> orders=service.checkout(userId);
        return ResponseEntity.ok(orders);
    }
    @GetMapping("/user/{userId}")
    public List<OrderDto> getOrdersByUser(@PathVariable Long userId){
        return service.getOrdersByUser(userId);
    }

}
