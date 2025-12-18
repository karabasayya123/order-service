package com.microservice.order_servicee.Service;

import com.microservice.order_servicee.Dto.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto placeOrder(OrderDto dto);

    OrderDto getOrderById(Long id);

    List<OrderDto> getAllOrders();

    List<OrderDto> checkout(Long userId);

    List<OrderDto> getOrdersByUser(Long userId);
}
