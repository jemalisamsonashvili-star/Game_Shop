package com.gamestore.dto.request;

import lombok.Data;

@Data
public class AddCartItemRequest {
    private Long gameId;
    private Long dlcId;
}
