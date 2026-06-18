package com.gamestore.service.impl;

import com.gamestore.dto.request.CreateReviewRequest;
import com.gamestore.dto.request.UpdateReviewRequest;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.dto.response.ReviewResponse;
import com.gamestore.entity.Game;
import com.gamestore.entity.Review;
import com.gamestore.entity.User;
import com.gamestore.exception.BadRequestException;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.ReviewMapper;
import com.gamestore.repository.GameRepository;
import com.gamestore.repository.LibraryRepository;
import com.gamestore.repository.ReviewRepository;
import com.gamestore.security.SecurityUtils;
import com.gamestore.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final GameRepository gameRepository;
    private final LibraryRepository libraryRepository;
    private final ReviewMapper reviewMapper;
    private final SecurityUtils securityUtils;

    @Override
    public PagedResponse<ReviewResponse> getGameReviews(Long gameId, Pageable pageable) {
        Page<Review> reviews = reviewRepository.findByGameId(gameId, pageable);
        return PagedResponse.of(reviews.map(reviewMapper::toResponse));
    }

    @Override
    @Transactional
    public ReviewResponse writeReview(Long gameId, CreateReviewRequest request) {
        User user = securityUtils.getCurrentUser();
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new ResourceNotFoundException("Game", gameId));

        if (reviewRepository.existsByUserIdAndGameId(user.getId(), gameId)) {
            throw new DuplicateResourceException("You have already reviewed this game");
        }

        boolean ownsGame = libraryRepository.existsByUserIdAndGameId(user.getId(), gameId);
        if (!ownsGame) {
            throw new BadRequestException("You can only review games you own");
        }

        Review review = Review.builder()
                .user(user)
                .game(game)
                .rating(request.getRating())
                .title(request.getTitle())
                .body(request.getBody())
                .isVerifiedPurchase(ownsGame)
                .build();

        Review savedReview = reviewRepository.save(review);
        updateGameRating(game);

        return reviewMapper.toResponse(savedReview);
    }

    @Override
    @Transactional
    public ReviewResponse editReview(Long id, UpdateReviewRequest request) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review", id));

        User currentUser = securityUtils.getCurrentUser();
        if (!review.getUser().getId().equals(currentUser.getId())) {
            throw new BadRequestException("You can only edit your own reviews");
        }

        review.setRating(request.getRating());
        review.setTitle(request.getTitle());
        review.setBody(request.getBody());

        Review updatedReview = reviewRepository.save(review);
        updateGameRating(review.getGame());

        return reviewMapper.toResponse(updatedReview);
    }

    @Override
    @Transactional
    public void deleteReview(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review", id));

        User currentUser = securityUtils.getCurrentUser();
        if (!review.getUser().getId().equals(currentUser.getId()) && currentUser.getRole() != User.Role.ROLE_ADMIN && currentUser.getRole() != User.Role.ROLE_MODERATOR) {
            throw new BadRequestException("You do not have permission to delete this review");
        }

        Game game = review.getGame();
        reviewRepository.delete(review);
        updateGameRating(game);
    }

    @Override
    @Transactional
    public void markHelpful(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review", id));
        review.setHelpfulCount(review.getHelpfulCount() + 1);
        reviewRepository.save(review);
    }

    @Override
    @Transactional
    public void removeHelpful(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review", id));
        if (review.getHelpfulCount() > 0) {
            review.setHelpfulCount(review.getHelpfulCount() - 1);
            reviewRepository.save(review);
        }
    }

    private void updateGameRating(Game game) {
        Double avg = reviewRepository.calculateAverageRating(game.getId());
        Long count = reviewRepository.countByGameId(game.getId());
        
        game.setAverageRating(avg != null ? BigDecimal.valueOf(avg) : BigDecimal.ZERO);
        game.setReviewCount(count.intValue());
        gameRepository.save(game);
    }
}
