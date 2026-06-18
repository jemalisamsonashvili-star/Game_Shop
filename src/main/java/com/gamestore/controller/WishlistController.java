package com.gamestore.controller;

import com.gamestore.dto.response.WishlistItemResponse;
import com.gamestore.service.WishlistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
@Tag(name = "Wishlist", description = "User wishlist management")
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping
    @Operation(summary = "Get current user's wishlist")
    public ResponseEntity<List<WishlistItemResponse>> getWishlist() {
        return ResponseEntity.ok(wishlistService.getWishlist());
    }

    @PostMapping("/{gameId}")
    @Operation(summary = "Add game to wishlist")
    public ResponseEntity<WishlistItemResponse> addGame(@PathVariable Long gameId) {
        return ResponseEntity.ok(wishlistService.addGame(gameId));
    }

    @DeleteMapping("/{gameId}")
    @Operation(summary = "Remove game from wishlist")
    public ResponseEntity<Void> removeGame(@PathVariable Long gameId) {
        wishlistService.removeGame(gameId);
        return ResponseEntity.noContent().build();
    }
}
