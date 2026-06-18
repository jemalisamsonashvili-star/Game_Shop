package com.gamestore.service;

import com.gamestore.dto.request.AddCartItemRequest;
import com.gamestore.dto.response.CartResponse;

public interface CartService {
    CartResponse getCart();
    CartResponse addItem(AddCartItemRequest request);
    CartResponse removeItem(Long itemId);
    void clearCart();
}
