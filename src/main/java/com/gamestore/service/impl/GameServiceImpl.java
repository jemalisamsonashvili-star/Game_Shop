package com.gamestore.service.impl;

import com.gamestore.dto.request.CreateGameRequest;
import com.gamestore.dto.request.GameFilterRequest;
import com.gamestore.dto.request.SetDiscountRequest;
import com.gamestore.dto.request.UpdateGameRequest;
import com.gamestore.dto.response.GameDetailResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.entity.*;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.GameMapper;
import com.gamestore.repository.*;
import com.gamestore.service.GameService;
import com.gamestore.util.SlugUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;
    private final DeveloperRepository developerRepository;
    private final PublisherRepository publisherRepository;
    private final AgeRatingRepository ageRatingRepository;
    private final CategoryRepository categoryRepository;
    private final PlatformRepository platformRepository;
    private final TagRepository tagRepository;
    private final GameMapper gameMapper;

    @Override
    public PagedResponse<GameResponse> findGames(GameFilterRequest filter, Pageable pageable) {
        Specification<Game> spec = GameSpecification.build(filter);
        Page<Game> games = gameRepository.findAll(spec, pageable);
        return PagedResponse.of(games.map(gameMapper::toResponse));
    }

    @Override
    public GameDetailResponse getGame(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game", id));
        return gameMapper.toDetailResponse(game);
    }

    @Override
    public GameDetailResponse getGameBySlug(String slug) {
        Game game = gameRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found with slug: " + slug));
        return gameMapper.toDetailResponse(game);
    }

    @Override
    public List<GameResponse> getFeaturedGames(Pageable pageable) {
        return gameRepository.findByIsFeaturedTrueAndIsActiveTrue(pageable)
                .stream()
                .map(gameMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public GameDetailResponse createGame(CreateGameRequest request) {
        String slug = SlugUtils.toSlug(request.getTitle());
        if (gameRepository.existsBySlug(slug)) {
            throw new DuplicateResourceException("Game with slug already exists: " + slug);
        }

        Developer developer = developerRepository.findById(request.getDeveloperId())
                .orElseThrow(() -> new ResourceNotFoundException("Developer", request.getDeveloperId()));
        Publisher publisher = publisherRepository.findById(request.getPublisherId())
                .orElseThrow(() -> new ResourceNotFoundException("Publisher", request.getPublisherId()));

        Game game = Game.builder()
                .title(request.getTitle())
                .slug(slug)
                .description(request.getDescription())
                .shortDescription(request.getShortDescription())
                .price(request.getPrice())
                .releaseDate(request.getReleaseDate())
                .coverImageUrl(request.getCoverImageUrl())
                .bannerImageUrl(request.getBannerImageUrl())
                .trailerUrl(request.getTrailerUrl())
                .developer(developer)
                .publisher(publisher)
                .build();

        if (request.getAgeRatingId() != null) {
            game.setAgeRating(ageRatingRepository.findById(request.getAgeRatingId()).orElse(null));
        }

        if (request.getCategoryIds() != null) {
            game.setCategories(new HashSet<>(categoryRepository.findAllById(request.getCategoryIds())));
        }
        if (request.getPlatformIds() != null) {
            game.setPlatforms(new HashSet<>(platformRepository.findAllById(request.getPlatformIds())));
        }
        if (request.getTagIds() != null) {
            game.setTags(new HashSet<>(tagRepository.findAllById(request.getTagIds())));
        }

        if (request.getScreenshots() != null) {
            int order = 0;
            for (String url : request.getScreenshots()) {
                game.getScreenshots().add(GameScreenshot.builder()
                        .game(game)
                        .imageUrl(url)
                        .sortOrder(order++)
                        .build());
            }
        }

        return gameMapper.toDetailResponse(gameRepository.save(game));
    }

    @Override
    @Transactional
    public GameDetailResponse updateGame(Long id, UpdateGameRequest request) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game", id));

        if (request.getTitle() != null) {
            String slug = SlugUtils.toSlug(request.getTitle());
            if (!slug.equals(game.getSlug()) && gameRepository.existsBySlug(slug)) {
                throw new DuplicateResourceException("Game with slug already exists: " + slug);
            }
            game.setTitle(request.getTitle());
            game.setSlug(slug);
        }
        if (request.getDescription() != null) game.setDescription(request.getDescription());
        if (request.getShortDescription() != null) game.setShortDescription(request.getShortDescription());
        if (request.getPrice() != null) {
            game.setPrice(request.getPrice());
            updateDiscountedPrice(game);
        }
        if (request.getReleaseDate() != null) game.setReleaseDate(request.getReleaseDate());
        if (request.getCoverImageUrl() != null) game.setCoverImageUrl(request.getCoverImageUrl());
        if (request.getBannerImageUrl() != null) game.setBannerImageUrl(request.getBannerImageUrl());
        if (request.getTrailerUrl() != null) game.setTrailerUrl(request.getTrailerUrl());

        if (request.getDeveloperId() != null) {
            game.setDeveloper(developerRepository.findById(request.getDeveloperId()).orElseThrow());
        }
        if (request.getPublisherId() != null) {
            game.setPublisher(publisherRepository.findById(request.getPublisherId()).orElseThrow());
        }
        if (request.getAgeRatingId() != null) {
            game.setAgeRating(ageRatingRepository.findById(request.getAgeRatingId()).orElse(null));
        }

        if (request.getCategoryIds() != null) {
            game.setCategories(new HashSet<>(categoryRepository.findAllById(request.getCategoryIds())));
        }
        if (request.getPlatformIds() != null) {
            game.setPlatforms(new HashSet<>(platformRepository.findAllById(request.getPlatformIds())));
        }
        if (request.getTagIds() != null) {
            game.setTags(new HashSet<>(tagRepository.findAllById(request.getTagIds())));
        }

        if (request.getScreenshots() != null) {
            game.getScreenshots().clear();
            int order = 0;
            for (String url : request.getScreenshots()) {
                game.getScreenshots().add(GameScreenshot.builder().game(game).imageUrl(url).sortOrder(order++).build());
            }
        }

        return gameMapper.toDetailResponse(gameRepository.save(game));
    }

    @Override
    @Transactional
    public void deleteGame(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game", id));
        game.setIsActive(false);
        gameRepository.save(game);
    }

    @Override
    @Transactional
    public GameDetailResponse toggleFeature(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game", id));
        game.setIsFeatured(!game.getIsFeatured());
        return gameMapper.toDetailResponse(gameRepository.save(game));
    }

    @Override
    @Transactional
    public GameDetailResponse setDiscount(Long id, SetDiscountRequest request) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game", id));
        game.setDiscountPercent(request.getDiscountPercent());
        updateDiscountedPrice(game);
        return gameMapper.toDetailResponse(gameRepository.save(game));
    }

    private void updateDiscountedPrice(Game game) {
        if (game.getDiscountPercent() != null && game.getDiscountPercent() > 0) {
            BigDecimal discountMultiplier = BigDecimal.valueOf(100 - game.getDiscountPercent()).divide(BigDecimal.valueOf(100));
            game.setDiscountedPrice(game.getPrice().multiply(discountMultiplier));
        } else {
            game.setDiscountedPrice(null);
        }
    }
}
