package com.microservice.order_servicee.Service;

import com.microservice.order_servicee.Dto.CartDto;
import com.microservice.order_servicee.Dto.InventoryDto;
import com.microservice.order_servicee.Dto.OrderDto;
import com.microservice.order_servicee.Dto.ProductDto;
import com.microservice.order_servicee.Entity.OrderEntity;
import com.microservice.order_servicee.FeignClient.CartClient;
import com.microservice.order_servicee.FeignClient.InventoryClient;
import com.microservice.order_servicee.FeignClient.ProductClient;
import com.microservice.order_servicee.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImplementation implements OrderService {
    @Autowired
    private OrderRepository repo;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private CartClient cartClient;

    @Autowired
    private InventoryClient inventoryClient;


    private OrderDto convertToDTO(OrderEntity entity) {
        OrderDto dto = new OrderDto();
        dto.setId(entity.getId());
        dto.setProductId(entity.getProductId());
        dto.setQuantity(entity.getQuantity());
        dto.setTotalPrice(entity.getTotalPrice());
        dto.setUserId(entity.getUserId());
        return dto;
    }
    private OrderEntity convertToEntity(OrderDto dto) {
        OrderEntity entity = new OrderEntity();
        entity.setProductId(dto.getProductId());
        entity.setQuantity(dto.getQuantity());
        entity.setTotalPrice(dto.getTotalPrice());
        entity.setUserId(dto.getUserId());
        return entity;
    }

    @Override
    public OrderDto placeOrder(OrderDto dto){

        //Check stock
        InventoryDto inventory =
                inventoryClient.getStockByProductId(dto.getProductId());

        if (inventory.getQuantity() < dto.getQuantity()) {
            throw new RuntimeException("Out of stock");
        }

        //Get product price
        ProductDto product =
                productClient.getProdById(dto.getProductId());

        double total = product.getPrice() * dto.getQuantity();
        dto.setTotalPrice(total);

        //Reduce stock
        inventoryClient.reduceStock(dto.getProductId(), dto.getQuantity());

        //Save order
        OrderEntity entity = convertToEntity(dto);
        OrderEntity saved = repo.save(entity);

        return convertToDTO(saved);
    }

    @Override
    public List<OrderDto> checkout(Long userId) {

        List<CartDto> cartItems = cartClient.getCartItems(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        List<OrderDto> orders = cartItems.stream().map(cart -> {

            //Check inventory
            InventoryDto inventory =
                    inventoryClient.getStockByProductId(cart.getProductId());

            if (inventory.getQuantity() < cart.getQuantity()) {
                throw new RuntimeException(
                        "Out of stock for productId: " + cart.getProductId()
                );
            }

            //Reduce inventory
            inventoryClient.reduceStock(
                    cart.getProductId(),
                    cart.getQuantity()
            );

            // Create order
            OrderDto dto = new OrderDto();
            dto.setProductId(cart.getProductId());
            dto.setQuantity(cart.getQuantity());
            dto.setTotalPrice(cart.getPrice() * cart.getQuantity());
            dto.setUserId(cart.getUserId());

            OrderEntity entity = convertToEntity(dto);
            OrderEntity saved = repo.save(entity);

            return convertToDTO(saved);

        }).collect(Collectors.toList());

        // Clear cart
        cartClient.clearCart(userId);

        return orders;
    }


    @Override
    public OrderDto getOrderById(Long id) {
        return repo.findById(id)
                .map(this::convertToDTO)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public List<OrderDto> getAllOrders() {
        return repo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrdersByUser(Long userId) {
        return repo.findByUserId(userId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

}
