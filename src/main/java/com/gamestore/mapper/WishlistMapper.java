package com.gamestore.mapper;

import com.gamestore.dto.response.WishlistItemResponse;
import com.gamestore.entity.Wishlist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WishlistMapper {

    @Mapping(target = "gameId", source = "game.id")
    @Mapping(target = "title", source = "game.title")
    @Mapping(target = "coverImageUrl", source = "game.coverImageUrl")
    @Mapping(target = "price", source = "game.price")
    @Mapping(target = "discountPercent", source = "game.discountPercent")
    @Mapping(target = "discountedPrice", source = "game.discountedPrice")
    WishlistItemResponse toItemResponse(Wishlist wishlist);
}
