package com.gamestore.service;

import com.gamestore.dto.request.CreateGameRequest;
import com.gamestore.dto.request.GameFilterRequest;
import com.gamestore.dto.request.SetDiscountRequest;
import com.gamestore.dto.request.UpdateGameRequest;
import com.gamestore.dto.response.GameDetailResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface GameService {
    PagedResponse<GameResponse> findGames(GameFilterRequest filter, Pageable pageable);
    GameDetailResponse getGame(Long id);
    GameDetailResponse getGameBySlug(String slug);
    List<GameResponse> getFeaturedGames(Pageable pageable);
    GameDetailResponse createGame(CreateGameRequest request);
    GameDetailResponse updateGame(Long id, UpdateGameRequest request);
    void deleteGame(Long id);
    GameDetailResponse toggleFeature(Long id);
    GameDetailResponse setDiscount(Long id, SetDiscountRequest request);
}
