package com.gamestore.service;

import com.gamestore.dto.request.CheckoutRequest;
import com.gamestore.dto.response.OrderResponse;
import com.gamestore.dto.response.PagedResponse;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    PagedResponse<OrderResponse> getMyOrders(Pageable pageable);
    OrderResponse getOrder(Long id);
    OrderResponse checkout(CheckoutRequest request);
    void cancelOrder(Long id);
    
    // Admin methods
    PagedResponse<OrderResponse> getAllOrders(Pageable pageable);
    OrderResponse getOrderAdmin(Long id);
    OrderResponse updateOrderStatus(Long id, String status);
}
