package com.ecommers.demo.ecommers.controller;

import com.ecommers.demo.ecommers.dto.OrderSummary;
import com.ecommers.demo.ecommers.dto.OrderSummaryDTO;
import com.ecommers.demo.ecommers.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Place order
    @PostMapping("/place")
    public OrderSummaryDTO placeOrder(@RequestBody OrderSummary order) {
        return orderService.placeOrder(order);
    }

    // Get order by ID
//    @GetMapping("/{id}")
//    public OrderSummaryDTO getOrderById(@PathVariable Long id) {
//        return orderService.getOrderById(id);
//    }

    // Get all orders of a user
    @GetMapping("/user/{userId}")
    public List<OrderSummaryDTO> getOrdersByUser(@PathVariable String userId) {
        return orderService.getOrdersByUser(userId);
    }

    // Get all orders (admin use case)
    @GetMapping
    public List<OrderSummaryDTO> getAllOrders() {
        return orderService.getAllOrders();
    }
}
