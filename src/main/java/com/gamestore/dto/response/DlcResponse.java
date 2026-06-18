package com.gamestore.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class DlcResponse {
    private Long id;
    private Long baseGameId;
    private String title;
    private String description;
    private BigDecimal price;
    private String coverImageUrl;
    private LocalDate releaseDate;
}
