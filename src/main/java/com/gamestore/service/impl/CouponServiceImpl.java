package com.gamestore.service.impl;

import com.gamestore.dto.request.CreateCouponRequest;
import com.gamestore.dto.request.ValidateCouponRequest;
import com.gamestore.dto.response.CouponValidationResponse;
import com.gamestore.entity.Coupon;
import com.gamestore.exception.DuplicateResourceException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.CouponMapper;
import com.gamestore.repository.CouponRepository;
import com.gamestore.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;
    private final CouponMapper couponMapper;

    @Override
    public CouponValidationResponse validateCoupon(ValidateCouponRequest request) {
        Coupon coupon = couponRepository.findByCode(request.getCode())
                .orElse(null);

        if (coupon == null || !coupon.getIsActive() || 
           (coupon.getExpiresAt() != null && coupon.getExpiresAt().isBefore(LocalDateTime.now())) ||
           (coupon.getMaxUses() != null && coupon.getUsedCount() >= coupon.getMaxUses())) {
            return CouponValidationResponse.builder()
                    .valid(false)
                    .message("Coupon is invalid or expired")
                    .build();
        }

        return couponMapper.toValidationResponse(coupon);
    }

    @Override
    public List<Coupon> getAllCoupons() {
        return couponRepository.findAll();
    }

    @Override
    @Transactional
    public Coupon createCoupon(CreateCouponRequest request) {
        if (couponRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Coupon code already exists");
        }
        Coupon coupon = Coupon.builder()
                .code(request.getCode().toUpperCase())
                .discountType(request.getDiscountType())
                .discountValue(request.getDiscountValue())
                .minOrderAmount(request.getMinOrderAmount())
                .maxUses(request.getMaxUses())
                .expiresAt(request.getExpiresAt())
                .build();
        return couponRepository.save(coupon);
    }

    @Override
    @Transactional
    public Coupon updateCoupon(Long id, CreateCouponRequest request) {
        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Coupon", id));

        if (!coupon.getCode().equalsIgnoreCase(request.getCode()) && couponRepository.existsByCode(request.getCode())) {
            throw new DuplicateResourceException("Coupon code already exists");
        }

        coupon.setCode(request.getCode().toUpperCase());
        coupon.setDiscountType(request.getDiscountType());
        coupon.setDiscountValue(request.getDiscountValue());
        coupon.setMinOrderAmount(request.getMinOrderAmount());
        coupon.setMaxUses(request.getMaxUses());
        coupon.setExpiresAt(request.getExpiresAt());

        return couponRepository.save(coupon);
    }

    @Override
    @Transactional
    public void deleteCoupon(Long id) {
        if (!couponRepository.existsById(id)) {
            throw new ResourceNotFoundException("Coupon", id);
        }
        couponRepository.deleteById(id);
    }
}
