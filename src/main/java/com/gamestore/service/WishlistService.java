package com.gamestore.service;

import com.gamestore.dto.response.WishlistItemResponse;

import java.util.List;

public interface WishlistService {
    List<WishlistItemResponse> getWishlist();
    WishlistItemResponse addGame(Long gameId);
    void removeGame(Long gameId);
}
