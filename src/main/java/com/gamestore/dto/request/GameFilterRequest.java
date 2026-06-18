package com.gamestore.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class GameFilterRequest {
    private String search;
    private Long categoryId;
    private Long platformId;
    private Long developerId;
    private Long publisherId;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private Integer minRating;
    private Boolean featured;
    private Boolean onSale;
    private Integer releaseYear;
}
