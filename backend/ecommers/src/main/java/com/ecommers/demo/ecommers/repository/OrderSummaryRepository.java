package com.ecommers.demo.ecommers.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommers.demo.ecommers.dto.OrderSummary;

import java.util.List;

public interface OrderSummaryRepository extends JpaRepository<OrderSummary, String> {
    List<OrderSummary> findByUserId(String userId);
}
