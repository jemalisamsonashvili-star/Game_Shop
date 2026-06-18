package com.gamestore.controller;

import com.gamestore.dto.request.CreateReviewRequest;
import com.gamestore.dto.request.UpdateReviewRequest;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.dto.response.ReviewResponse;
import com.gamestore.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@Tag(name = "Reviews", description = "Game reviews management")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/game/{gameId}")
    @Operation(summary = "Get reviews for a game")
    public ResponseEntity<PagedResponse<ReviewResponse>> getGameReviews(
            @PathVariable Long gameId, @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(reviewService.getGameReviews(gameId, pageable));
    }

    @PostMapping("/game/{gameId}")
    @Operation(summary = "Write a review")
    public ResponseEntity<ReviewResponse> writeReview(
            @PathVariable Long gameId, @Valid @RequestBody CreateReviewRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.writeReview(gameId, request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Edit a review")
    public ResponseEntity<ReviewResponse> editReview(
            @PathVariable Long id, @Valid @RequestBody UpdateReviewRequest request) {
        return ResponseEntity.ok(reviewService.editReview(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a review")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/helpful")
    @Operation(summary = "Mark review as helpful")
    public ResponseEntity<Void> markHelpful(@PathVariable Long id) {
        reviewService.markHelpful(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/helpful")
    @Operation(summary = "Remove helpful mark")
    public ResponseEntity<Void> removeHelpful(@PathVariable Long id) {
        reviewService.removeHelpful(id);
        return ResponseEntity.noContent().build();
    }
}
