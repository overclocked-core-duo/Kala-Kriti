package com.kalakriti.orderservice.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kalakriti.orderservice.entity.Order;
import com.kalakriti.orderservice.entity.OrderItem;
import com.kalakriti.orderservice.mapper.OrderMapper;
import com.kalakriti.orderservice.repository.OrderRepository;
import com.kalakriti.sharedlibrary.dto.OrderDto;
import com.kalakriti.sharedlibrary.exception.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderDto createOrder(Order orderRequest) {
        Order order = new Order();
        order.setUserId(orderRequest.getUserId());
        order.setStatus(orderRequest.getStatus());
        order.setTotalAmount(calculateTotal(orderRequest.getItems()));
        if (orderRequest.getItems() != null) {
            orderRequest.getItems().forEach(item -> {
                OrderItem orderItem = new OrderItem();
                orderItem.setArtworkId(item.getArtworkId());
                orderItem.setQuantity(item.getQuantity());
                orderItem.setPrice(item.getPrice());
                order.addItem(orderItem);
            });
        }
        Order saved = orderRepository.save(order);
        return OrderMapper.toDto(saved);
    }

    public List<OrderDto> getOrdersForUser(Long userId) {
        return orderRepository.findByUserId(userId).stream()
                .map(OrderMapper::toDto)
                .toList();
    }

    public OrderDto getOrder(Long id) {
        return orderRepository.findById(id)
                .map(OrderMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    @Transactional
    public OrderDto updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        order.setStatus(status);
        return OrderMapper.toDto(orderRepository.save(order));
    }

    private double calculateTotal(List<OrderItem> items) {
        if (items == null) {
            return 0.0;
        }
        return items.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }
}
