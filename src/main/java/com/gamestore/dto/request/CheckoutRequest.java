package com.gamestore.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CheckoutRequest {
    private String couponCode;

    @NotBlank
    private String paymentMethod;
}
