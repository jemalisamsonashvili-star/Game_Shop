package com.gamestore.mapper;

import com.gamestore.dto.response.CartItemResponse;
import com.gamestore.dto.response.CartResponse;
import com.gamestore.entity.Cart;
import com.gamestore.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CartMapper {

    default CartResponse toResponse(Cart cart, List<CartItemResponse> items, BigDecimal subtotal) {
        CartResponse response = new CartResponse();
        response.setId(cart.getId());
        response.setItems(items);
        response.setItemCount(items.size());
        response.setSubtotal(subtotal);
        return response;
    }

    @Mapping(target = "gameId", source = "game.id")
    @Mapping(target = "dlcId", source = "dlc.id")
    @Mapping(target = "title", expression = "java(item.getGame() != null ? item.getGame().getTitle() : item.getDlc().getTitle())")
    @Mapping(target = "coverImageUrl", expression = "java(item.getGame() != null ? item.getGame().getCoverImageUrl() : item.getDlc().getCoverImageUrl())")
    @Mapping(target = "currentPrice", expression = "java(item.getGame() != null ? (item.getGame().getDiscountedPrice() != null ? item.getGame().getDiscountedPrice() : item.getGame().getPrice()) : item.getDlc().getPrice())")
    @Mapping(target = "discountPercent", expression = "java(item.getGame() != null ? item.getGame().getDiscountPercent() : 0)")
    CartItemResponse toItemResponse(CartItem item);
}
