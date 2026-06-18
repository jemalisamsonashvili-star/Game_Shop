package com.gamestore.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemResponse {
    private Long id;
    private Long gameId;
    private Long dlcId;
    private String title;
    private String coverImageUrl;
    private BigDecimal priceAtAdd;
    private BigDecimal currentPrice;
    private Integer discountPercent;
}
