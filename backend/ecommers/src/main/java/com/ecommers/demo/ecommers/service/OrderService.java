package com.ecommers.demo.ecommers.service;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ecommers.demo.ecommers.dto.OrderMapper;
import com.ecommers.demo.ecommers.dto.OrderSummary;
import com.ecommers.demo.ecommers.dto.OrderSummaryDTO;
import com.ecommers.demo.ecommers.repository.OrderSummaryRepository;

@Service
public class OrderService {

    private final OrderSummaryRepository orderRepo;

    public OrderService(OrderSummaryRepository orderRepo) {
        this.orderRepo = orderRepo;
    }

    public OrderSummaryDTO placeOrder(OrderSummary order) {
        OrderSummary savedOrder = orderRepo.save(order);
        return OrderMapper.toDTO(savedOrder);
    }
    
//    public OrderSummaryDTO getOrderById(Long id) {
//        return orderRepo.findById(id)
//                .map(OrderMapper::toDTO)
//                .orElse(null);
//    }

  
    public List<OrderSummaryDTO> getOrdersByUser(String userId) {
        return orderRepo.findByUserId(userId)
                .stream()
                .map(OrderMapper::toDTO)
                .collect(Collectors.toList());
    }

   
    public List<OrderSummaryDTO> getAllOrders() {
        return orderRepo.findAll()
                .stream()
                .map(OrderMapper::toDTO)
                .collect(Collectors.toList());
    }
}
