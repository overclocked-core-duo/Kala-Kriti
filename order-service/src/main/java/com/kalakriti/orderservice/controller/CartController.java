package com.kalakriti.orderservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kalakriti.orderservice.entity.CartItem;
import com.kalakriti.orderservice.service.CartService;
import com.kalakriti.sharedlibrary.dto.ApiResponse;
import com.kalakriti.sharedlibrary.dto.CartItemDto;

@RestController
@RequestMapping("/api/cart")
@Validated
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<CartItemDto> addItem(@RequestBody @Validated CartItem cartItem) {
        return ResponseEntity.ok(cartService.addOrUpdateCartItem(cartItem));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CartItemDto>> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getCartForUser(userId));
    }

    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<ApiResponse> removeItem(@PathVariable Long cartItemId) {
        cartService.removeItem(cartItemId);
        return ResponseEntity.ok(ApiResponse.success("Cart item removed"));
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<ApiResponse> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.ok(ApiResponse.success("Cart cleared"));
    }
}
