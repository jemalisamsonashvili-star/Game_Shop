package com.gamestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CreateDlcRequest {
    @NotNull
    private Long baseGameId;

    @NotBlank @Size(max = 200)
    private String title;

    private String description;

    @NotNull @DecimalMin("0.00")
    private BigDecimal price;

    private String coverImageUrl;
    private LocalDate releaseDate;
}
