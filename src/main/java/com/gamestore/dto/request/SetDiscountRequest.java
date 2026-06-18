package com.gamestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SetDiscountRequest {
    @NotNull @Min(0) @Max(100)
    private Integer discountPercent;
}
