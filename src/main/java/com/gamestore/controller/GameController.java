package com.gamestore.controller;

import com.gamestore.dto.request.CreateGameRequest;
import com.gamestore.dto.request.GameFilterRequest;
import com.gamestore.dto.request.SetDiscountRequest;
import com.gamestore.dto.request.UpdateGameRequest;
import com.gamestore.dto.response.GameDetailResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.service.GameService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
@Tag(name = "Games", description = "Game catalog management")
public class GameController {

    private final GameService gameService;

    @GetMapping
    @Operation(summary = "List all games with optional filters and pagination")
    public ResponseEntity<PagedResponse<GameResponse>> getGames(
            @ParameterObject @ModelAttribute GameFilterRequest filter,
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(gameService.findGames(filter, pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get game details by ID")
    public ResponseEntity<GameDetailResponse> getGame(@PathVariable Long id) {
        return ResponseEntity.ok(gameService.getGame(id));
    }

    @GetMapping("/slug/{slug}")
    @Operation(summary = "Get game by URL slug")
    public ResponseEntity<GameDetailResponse> getGameBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(gameService.getGameBySlug(slug));
    }

    @GetMapping("/featured")
    @Operation(summary = "Get featured games")
    public ResponseEntity<List<GameResponse>> getFeaturedGames(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(gameService.getFeaturedGames(pageable));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new game")
    public ResponseEntity<GameDetailResponse> createGame(@Valid @RequestBody CreateGameRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gameService.createGame(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update game")
    public ResponseEntity<GameDetailResponse> updateGame(
            @PathVariable Long id, @Valid @RequestBody UpdateGameRequest request) {
        return ResponseEntity.ok(gameService.updateGame(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Soft-delete game")
    public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/feature")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Toggle featured status")
    public ResponseEntity<GameDetailResponse> toggleFeature(@PathVariable Long id) {
        return ResponseEntity.ok(gameService.toggleFeature(id));
    }

    @PutMapping("/{id}/discount")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Set discount percentage")
    public ResponseEntity<GameDetailResponse> setDiscount(
            @PathVariable Long id, @Valid @RequestBody SetDiscountRequest request) {
        return ResponseEntity.ok(gameService.setDiscount(id, request));
    }
}
