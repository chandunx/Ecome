package com.ecommers.demo.ecommers.dto;

import java.util.stream.Collectors;

public class OrderMapper {

    public static OrderSummaryDTO toDTO(OrderSummary order) {
        OrderSummaryDTO dto = new OrderSummaryDTO();
        dto.setUserId(order.getUserId());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setStatus(order.getStatus());
        dto.setOrderDate(order.getOrderDate());

        dto.setItems(order.getItems().stream().map(item -> {
            OrderItemDTO itemDTO = new OrderItemDTO();
            itemDTO.setProductId(item.getProductId());
            itemDTO.setProductName(item.getProductName());
            itemDTO.setQuantity(item.getQuantity());
            itemDTO.setPrice(item.getPrice());
            return itemDTO;
        }).collect(Collectors.toList()));

        return dto;
    }
}
