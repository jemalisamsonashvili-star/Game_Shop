package com.gamestore.service.impl;

import com.gamestore.dto.request.CheckoutRequest;
import com.gamestore.dto.response.OrderResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.entity.*;
import com.gamestore.exception.BadRequestException;
import com.gamestore.exception.CartEmptyException;
import com.gamestore.exception.InvalidCouponException;
import com.gamestore.exception.ResourceNotFoundException;
import com.gamestore.mapper.OrderMapper;
import com.gamestore.repository.*;
import com.gamestore.security.SecurityUtils;
import com.gamestore.service.OrderService;
import com.gamestore.util.OrderNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final LibraryRepository libraryRepository;
    private final CouponRepository couponRepository;
    private final OrderMapper orderMapper;
    private final SecurityUtils securityUtils;
    private final OrderNumberGenerator orderNumberGenerator;

    @Override
    public PagedResponse<OrderResponse> getMyOrders(Pageable pageable) {
        Long userId = securityUtils.getCurrentUserId();
        Page<Order> orders = orderRepository.findByUserId(userId, pageable);
        return PagedResponse.of(orders.map(orderMapper::toResponse));
    }

    @Override
    public OrderResponse getOrder(Long id) {
        Long userId = securityUtils.getCurrentUserId();
        Order order = orderRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", id));
        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public OrderResponse checkout(CheckoutRequest request) {
        User user = securityUtils.getCurrentUser();
        Cart cart = cartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new CartEmptyException("Cart is empty"));

        if (cart.getItems().isEmpty()) {
            throw new CartEmptyException("Cart is empty");
        }

        // Calculate Subtotal based on current prices
        BigDecimal subtotal = BigDecimal.ZERO;
        for (CartItem item : cart.getItems()) {
            BigDecimal price = BigDecimal.ZERO;
            if (item.getGame() != null) {
                price = item.getGame().getDiscountedPrice() != null ? item.getGame().getDiscountedPrice() : item.getGame().getPrice();
            } else if (item.getDlc() != null) {
                price = item.getDlc().getPrice();
            }
            subtotal = subtotal.add(price);
        }

        // Apply Coupon
        BigDecimal discountAmount = BigDecimal.ZERO;
        Coupon coupon = null;
        if (request.getCouponCode() != null && !request.getCouponCode().trim().isEmpty()) {
            coupon = couponRepository.findByCode(request.getCouponCode())
                    .orElseThrow(() -> new InvalidCouponException("Coupon not found"));

            if (!coupon.getIsActive() || (coupon.getExpiresAt() != null && coupon.getExpiresAt().isBefore(LocalDateTime.now()))) {
                throw new InvalidCouponException("Coupon is expired or inactive");
            }
            if (coupon.getMinOrderAmount() != null && subtotal.compareTo(coupon.getMinOrderAmount()) < 0) {
                throw new InvalidCouponException("Order subtotal is less than coupon minimum");
            }
            if (coupon.getMaxUses() != null && coupon.getUsedCount() >= coupon.getMaxUses()) {
                throw new InvalidCouponException("Coupon usage limit reached");
            }

            if (coupon.getDiscountType() == Coupon.DiscountType.FIXED) {
                discountAmount = coupon.getDiscountValue();
            } else if (coupon.getDiscountType() == Coupon.DiscountType.PERCENTAGE) {
                discountAmount = subtotal.multiply(coupon.getDiscountValue().divide(BigDecimal.valueOf(100)));
            }
            
            if (discountAmount.compareTo(subtotal) > 0) {
                discountAmount = subtotal; // Can't discount more than total
            }
            
            coupon.setUsedCount(coupon.getUsedCount() + 1);
            couponRepository.save(coupon);
        }

        BigDecimal totalAmount = subtotal.subtract(discountAmount);

        // Create Order
        Order order = Order.builder()
                .user(user)
                .orderNumber(orderNumberGenerator.generate())
                .subtotal(subtotal)
                .discountAmount(discountAmount)
                .totalAmount(totalAmount)
                .coupon(coupon)
                .paymentMethod(request.getPaymentMethod())
                .status(Order.OrderStatus.COMPLETED) // Auto-complete for this project
                .paymentStatus(Order.PaymentStatus.PAID)
                .build();

        // Add Order Items and populate Library
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            Library libraryEntry = new Library();
            libraryEntry.setUser(user);
            libraryEntry.setOrder(order);

            if (cartItem.getGame() != null) {
                orderItem.setGame(cartItem.getGame());
                orderItem.setTitle(cartItem.getGame().getTitle());
                orderItem.setPrice(cartItem.getGame().getDiscountedPrice() != null ? cartItem.getGame().getDiscountedPrice() : cartItem.getGame().getPrice());
                libraryEntry.setGame(cartItem.getGame());
            } else if (cartItem.getDlc() != null) {
                orderItem.setDlc(cartItem.getDlc());
                orderItem.setTitle(cartItem.getDlc().getTitle());
                orderItem.setPrice(cartItem.getDlc().getPrice());
                libraryEntry.setDlc(cartItem.getDlc());
            }

            order.getItems().add(orderItem);
            libraryRepository.save(libraryEntry);
        }

        orderRepository.save(order);

        // Clear cart
        cart.getItems().clear();
        cartRepository.save(cart);

        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public void cancelOrder(Long id) {
        Long userId = securityUtils.getCurrentUserId();
        Order order = orderRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", id));

        if (order.getStatus() != Order.OrderStatus.PENDING) {
            throw new BadRequestException("Only pending orders can be cancelled");
        }
        order.setStatus(Order.OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    @Override
    public PagedResponse<OrderResponse> getAllOrders(Pageable pageable) {
        Page<Order> orders = orderRepository.findAll(pageable);
        return PagedResponse.of(orders.map(orderMapper::toResponse));
    }

    @Override
    public OrderResponse getOrderAdmin(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", id));
        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public OrderResponse updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", id));
        try {
            order.setStatus(Order.OrderStatus.valueOf(status.toUpperCase()));
            return orderMapper.toResponse(orderRepository.save(order));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid order status");
        }
    }
}
