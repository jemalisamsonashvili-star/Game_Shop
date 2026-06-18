package com.gamestore.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemResponse {
    private Long id;
    private Long gameId;
    private Long dlcId;
    private String title;
    private BigDecimal price;
}
