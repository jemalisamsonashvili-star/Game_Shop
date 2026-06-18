package com.gamestore.mapper;

import com.gamestore.dto.response.CouponValidationResponse;
import com.gamestore.entity.Coupon;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CouponMapper {

    @Mapping(target = "valid", constant = "true")
    @Mapping(target = "message", constant = "Coupon applied successfully")
    CouponValidationResponse toValidationResponse(Coupon coupon);
}
