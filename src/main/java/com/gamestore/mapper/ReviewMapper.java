package com.gamestore.mapper;

import com.gamestore.dto.response.ReviewResponse;
import com.gamestore.entity.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReviewMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "username", source = "user.username")
    @Mapping(target = "avatarUrl", source = "user.avatarUrl")
    @Mapping(target = "gameId", source = "game.id")
    ReviewResponse toResponse(Review review);
}
