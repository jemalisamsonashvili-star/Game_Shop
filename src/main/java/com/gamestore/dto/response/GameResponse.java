package com.gamestore.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class GameResponse {
    private Long id;
    private String title;
    private String slug;
    private String shortDescription;
    private BigDecimal price;
    private Integer discountPercent;
    private BigDecimal discountedPrice;
    private LocalDate releaseDate;
    private String coverImageUrl;
    private String developerName;
    private String publisherName;
    private BigDecimal averageRating;
    private Integer reviewCount;
    private Boolean isFeatured;
}
