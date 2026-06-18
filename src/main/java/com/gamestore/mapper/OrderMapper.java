package com.gamestore.mapper;

import com.gamestore.dto.response.OrderItemResponse;
import com.gamestore.dto.response.OrderResponse;
import com.gamestore.entity.Order;
import com.gamestore.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "couponCode", source = "coupon.code")
    OrderResponse toResponse(Order order);

    @Mapping(target = "gameId", source = "game.id")
    @Mapping(target = "dlcId", source = "dlc.id")
    OrderItemResponse toItemResponse(OrderItem item);
}
