package com.gamestore.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GameDetailResponse {
    private Long id;
    private String title;
    private String slug;
    private String description;
    private String shortDescription;
    private BigDecimal price;
    private Integer discountPercent;
    private BigDecimal discountedPrice;
    private LocalDate releaseDate;
    private String coverImageUrl;
    private String bannerImageUrl;
    private String trailerUrl;
    
    private DeveloperResponse developer;
    private PublisherResponse publisher;
    private String ageRating;
    
    private List<CategoryResponse> categories;
    private List<PlatformResponse> platforms;
    private List<TagResponse> tags;
    private List<String> screenshots;
    
    private BigDecimal averageRating;
    private Integer reviewCount;
    private Boolean isFeatured;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
