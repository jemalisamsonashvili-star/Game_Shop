package com.gamestore.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class WishlistItemResponse {
    private Long id;
    private Long gameId;
    private String title;
    private String coverImageUrl;
    private BigDecimal price;
    private Integer discountPercent;
    private BigDecimal discountedPrice;
    private LocalDateTime addedAt;
}
