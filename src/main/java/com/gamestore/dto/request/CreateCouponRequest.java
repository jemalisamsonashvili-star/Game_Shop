package com.gamestore.dto.request;

import com.gamestore.entity.Coupon.DiscountType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CreateCouponRequest {
    @NotBlank @Size(max = 50)
    private String code;

    @NotNull
    private DiscountType discountType;

    @NotNull @DecimalMin("0.00")
    private BigDecimal discountValue;

    @DecimalMin("0.00")
    private BigDecimal minOrderAmount;

    private Integer maxUses;
    private LocalDateTime expiresAt;
}
