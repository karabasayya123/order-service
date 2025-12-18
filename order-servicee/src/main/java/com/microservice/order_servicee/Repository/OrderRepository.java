package com.microservice.order_servicee.Repository;

import com.microservice.order_servicee.Entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity,Long> {

    List<OrderEntity> findByUserId(Long userId);
}
