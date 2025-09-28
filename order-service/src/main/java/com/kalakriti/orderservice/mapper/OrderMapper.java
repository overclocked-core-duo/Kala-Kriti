package com.kalakriti.orderservice.mapper;

import java.util.List;

import com.kalakriti.orderservice.entity.CartItem;
import com.kalakriti.orderservice.entity.Order;
import com.kalakriti.orderservice.entity.OrderItem;
import com.kalakriti.sharedlibrary.dto.CartItemDto;
import com.kalakriti.sharedlibrary.dto.OrderDto;
import com.kalakriti.sharedlibrary.dto.OrderItemDto;

public final class OrderMapper {

    private OrderMapper() {
    }

    public static OrderDto toDto(Order order) {
        List<OrderItemDto> items = order.getItems().stream()
                .map(OrderMapper::toDto)
                .toList();
        return new OrderDto(
                order.getId(),
                order.getUserId(),
                order.getOrderDate(),
                order.getStatus(),
                order.getTotalAmount(),
                items
        );
    }

    public static OrderItemDto toDto(OrderItem item) {
        return new OrderItemDto(
                item.getId(),
                item.getArtworkId(),
                item.getQuantity(),
                item.getPrice()
        );
    }

    public static CartItemDto toDto(CartItem item) {
        return new CartItemDto(
                item.getId(),
                item.getUserId(),
                item.getArtworkId(),
                item.getQuantity(),
                item.getCreatedAt()
        );
    }
}
