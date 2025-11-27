package com.restaurant.controller;

import com.restaurant.dto.OrderItemRequest;
import com.restaurant.dto.OrderRequest;
import com.restaurant.entity.*;
import com.restaurant.repository.MenuRepository;
import com.restaurant.repository.OrderRepository;
import com.restaurant.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private MenuRepository menuRepository;
    
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest request, 
                                            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        // In production, extract user from JWT token
        // For now, we'll use a default user or get from request
        Long userId = 1L; // Default user, should be extracted from token
        Optional<User> userOpt = userRepository.findById(userId);
        
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Order order = new Order();
        order.setUser(userOpt.get());
        order.setReceiverName(request.getReceiverName());
        order.setReceiverPhone(request.getReceiverPhone());
        order.setReceiverAddress(request.getReceiverAddress());
        order.setDeliveryTime(request.getDeliveryTime());
        order.setStatus("Cửa hàng đã nhận đơn");
        
        List<OrderItem> items = new ArrayList<>();
        double totalAmount = 0.0;
        
        for (OrderItemRequest itemRequest : request.getItems()) {
            Optional<Menu> menuOpt = menuRepository.findById(itemRequest.getMenuId());
            if (menuOpt.isPresent()) {
                Menu menu = menuOpt.get();
                OrderItem item = new OrderItem();
                item.setOrder(order);
                item.setMenu(menu);
                item.setQuantity(itemRequest.getQuantity());
                item.setPrice(menu.getPrice());
                items.add(item);
                totalAmount += menu.getPrice().doubleValue() * itemRequest.getQuantity();
            }
        }
        
        order.setItems(items);
        order.setTotalAmount(totalAmount);
        
        return ResponseEntity.ok(orderRepository.save(order));
    }
    
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        // In production, filter by user from token
        Long userId = 1L;
        return ResponseEntity.ok(orderRepository.findByUserId(userId));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Optional<Order> order = orderRepository.findById(id);
        return order.map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, @RequestBody String status) {
        Optional<Order> orderOpt = orderRepository.findById(id);
        if (orderOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Order order = orderOpt.get();
        order.setStatus(status);
        return ResponseEntity.ok(orderRepository.save(order));
    }
}

