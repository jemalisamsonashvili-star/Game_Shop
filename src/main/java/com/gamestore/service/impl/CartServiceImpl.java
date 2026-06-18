package com.gamestore.service.impl;

import com.gamestore.dto.request.AddCartItemRequest;
import com.gamestore.dto.response.CartItemResponse;
import com.gamestore.dto.response.CartResponse;
import com.gamestore.entity.Cart;
import com.gamestore.entity.CartItem;
import com.gamestore.entity.Dlc;
import com.gamestore.entity.Game;
import com.gamestore.exception.BadRequestException;
import com.gamestore.exception.GameAlreadyOwnedException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.CartMapper;
import com.gamestore.repository.*;
import com.gamestore.security.SecurityUtils;
import com.gamestore.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final GameRepository gameRepository;
    private final DlcRepository dlcRepository;
    private final LibraryRepository libraryRepository;
    private final CartMapper cartMapper;
    private final SecurityUtils securityUtils;

    @Override
    public CartResponse getCart() {
        Cart cart = getMyCart();
        return toCartResponse(cart);
    }

    @Override
    @Transactional
    public CartResponse addItem(AddCartItemRequest request) {
        Cart cart = getMyCart();
        Long userId = securityUtils.getCurrentUserId();

        if (request.getGameId() != null) {
            if (libraryRepository.existsByUserIdAndGameId(userId, request.getGameId())) {
                throw new GameAlreadyOwnedException("You already own this game");
            }
            if (cartItemRepository.findByCartIdAndGameId(cart.getId(), request.getGameId()).isPresent()) {
                throw new BadRequestException("Game is already in cart");
            }
            Game game = gameRepository.findById(request.getGameId())
                    .orElseThrow(() -> new ResourceNotFoundException("Game", request.getGameId()));
            
            CartItem item = CartItem.builder()
                    .cart(cart)
                    .game(game)
                    .priceAtAdd(game.getDiscountedPrice() != null ? game.getDiscountedPrice() : game.getPrice())
                    .build();
            cart.getItems().add(item);
            
        } else if (request.getDlcId() != null) {
            Dlc dlc = dlcRepository.findById(request.getDlcId())
                    .orElseThrow(() -> new ResourceNotFoundException("DLC", request.getDlcId()));
            
            // Check if user owns base game
            if (!libraryRepository.existsByUserIdAndGameId(userId, dlc.getBaseGame().getId())) {
                throw new BadRequestException("You must own the base game to buy this DLC");
            }
            if (libraryRepository.findByUserIdAndDlcId(userId, request.getDlcId()).isPresent()) {
                throw new GameAlreadyOwnedException("You already own this DLC");
            }
            if (cartItemRepository.findByCartIdAndDlcId(cart.getId(), request.getDlcId()).isPresent()) {
                throw new BadRequestException("DLC is already in cart");
            }
            
            CartItem item = CartItem.builder()
                    .cart(cart)
                    .dlc(dlc)
                    .priceAtAdd(dlc.getPrice())
                    .build();
            cart.getItems().add(item);
        } else {
            throw new BadRequestException("Must specify gameId or dlcId");
        }

        return toCartResponse(cartRepository.save(cart));
    }

    @Override
    @Transactional
    public CartResponse removeItem(Long itemId) {
        Cart cart = getMyCart();
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("CartItem", itemId));
        if (!item.getCart().getId().equals(cart.getId())) {
            throw new BadRequestException("Item does not belong to your cart");
        }
        cart.getItems().remove(item);
        cartItemRepository.delete(item);
        return toCartResponse(cartRepository.save(cart));
    }

    @Override
    @Transactional
    public void clearCart() {
        Cart cart = getMyCart();
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    private Cart getMyCart() {
        Long userId = securityUtils.getCurrentUserId();
        return cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Cart c = new Cart();
                    c.setUser(securityUtils.getCurrentUser());
                    return cartRepository.save(c);
                });
    }

    private CartResponse toCartResponse(Cart cart) {
        List<CartItemResponse> itemResponses = cart.getItems().stream()
                .map(cartMapper::toItemResponse)
                .collect(Collectors.toList());

        BigDecimal subtotal = itemResponses.stream()
                .map(CartItemResponse::getCurrentPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return cartMapper.toResponse(cart, itemResponses, subtotal);
    }
}
