package com.gamestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class UpdateGameRequest {
    @Size(max = 200)
    private String title;
    private String description;

    @Size(max = 500)
    private String shortDescription;

    @DecimalMin("0.00")
    private BigDecimal price;

    private LocalDate releaseDate;
    private String coverImageUrl;
    private String bannerImageUrl;
    private String trailerUrl;
    private Long developerId;
    private Long publisherId;
    private Long ageRatingId;
    private List<Long> categoryIds;
    private List<Long> platformIds;
    private List<Long> tagIds;
    private List<String> screenshots;
}
