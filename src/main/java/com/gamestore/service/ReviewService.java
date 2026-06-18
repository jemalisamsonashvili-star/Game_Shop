package com.gamestore.service;

import com.gamestore.dto.request.CreateReviewRequest;
import com.gamestore.dto.request.UpdateReviewRequest;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.dto.response.ReviewResponse;
import org.springframework.data.domain.Pageable;

public interface ReviewService {
    PagedResponse<ReviewResponse> getGameReviews(Long gameId, Pageable pageable);
    ReviewResponse writeReview(Long gameId, CreateReviewRequest request);
    ReviewResponse editReview(Long id, UpdateReviewRequest request);
    void deleteReview(Long id);
    void markHelpful(Long id);
    void removeHelpful(Long id);
}
