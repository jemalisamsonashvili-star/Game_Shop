package com.gamestore.service;

import com.gamestore.dto.request.CreateCouponRequest;
import com.gamestore.dto.request.ValidateCouponRequest;
import com.gamestore.dto.response.CouponValidationResponse;
import com.gamestore.entity.Coupon;

import java.util.List;

public interface CouponService {
    CouponValidationResponse validateCoupon(ValidateCouponRequest request);
    List<Coupon> getAllCoupons();
    Coupon createCoupon(CreateCouponRequest request);
    Coupon updateCoupon(Long id, CreateCouponRequest request);
    void deleteCoupon(Long id);
}
