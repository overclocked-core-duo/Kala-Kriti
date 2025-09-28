package com.kalakriti.orderservice.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kalakriti.orderservice.entity.CartItem;
import com.kalakriti.orderservice.mapper.OrderMapper;
import com.kalakriti.orderservice.repository.CartItemRepository;
import com.kalakriti.sharedlibrary.dto.CartItemDto;
import com.kalakriti.sharedlibrary.exception.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class CartService {

    private final CartItemRepository cartItemRepository;

    public CartService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    @Transactional
    public CartItemDto addOrUpdateCartItem(CartItem request) {
        CartItem item = cartItemRepository.findByUserIdAndArtworkId(request.getUserId(), request.getArtworkId())
                .orElseGet(CartItem::new);
        item.setUserId(request.getUserId());
        item.setArtworkId(request.getArtworkId());
        item.setQuantity(request.getQuantity());
        CartItem saved = cartItemRepository.save(item);
        return OrderMapper.toDto(saved);
    }

    public List<CartItemDto> getCartForUser(Long userId) {
        return cartItemRepository.findByUserId(userId).stream()
                .map(OrderMapper::toDto)
                .toList();
    }

    @Transactional
    public void removeItem(Long cartItemId) {
        if (!cartItemRepository.existsById(cartItemId)) {
            throw new ResourceNotFoundException("Cart item not found with id: " + cartItemId);
        }
        cartItemRepository.deleteById(cartItemId);
    }

    @Transactional
    public void clearCart(Long userId) {
        cartItemRepository.findByUserId(userId)
                .forEach(cartItemRepository::delete);
    }
}
