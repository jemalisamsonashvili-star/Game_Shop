package com.gamestore.service.impl;

import com.gamestore.dto.response.WishlistItemResponse;
import com.gamestore.entity.Game;
import com.gamestore.entity.User;
import com.gamestore.entity.Wishlist;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.WishlistMapper;
import com.gamestore.repository.GameRepository;
import com.gamestore.repository.WishlistRepository;
import com.gamestore.security.SecurityUtils;
import com.gamestore.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final GameRepository gameRepository;
    private final WishlistMapper wishlistMapper;
    private final SecurityUtils securityUtils;

    @Override
    public List<WishlistItemResponse> getWishlist() {
        Long userId = securityUtils.getCurrentUserId();
        return wishlistRepository.findByUserId(userId).stream()
                .map(wishlistMapper::toItemResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public WishlistItemResponse addGame(Long gameId) {
        User user = securityUtils.getCurrentUser();
        if (wishlistRepository.existsByUserIdAndGameId(user.getId(), gameId)) {
            throw new DuplicateResourceException("Game already in wishlist");
        }
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new ResourceNotFoundException("Game", gameId));

        Wishlist wishlist = Wishlist.builder()
                .user(user)
                .game(game)
                .build();
        return wishlistMapper.toItemResponse(wishlistRepository.save(wishlist));
    }

    @Override
    @Transactional
    public void removeGame(Long gameId) {
        Long userId = securityUtils.getCurrentUserId();
        wishlistRepository.deleteByUserIdAndGameId(userId, gameId);
    }
}
