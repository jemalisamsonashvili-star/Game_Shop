package com.gamestore.mapper;

import com.gamestore.dto.response.GameDetailResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.entity.Game;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {
    CategoryMapper.class, DeveloperMapper.class, PublisherMapper.class,
    PlatformMapper.class, TagMapper.class, GameScreenshotMapper.class
})
public interface GameMapper {

    @Mapping(target = "developerName", source = "developer.name")
    @Mapping(target = "publisherName", source = "publisher.name")
    GameResponse toResponse(Game game);

    @Mapping(target = "ageRating", source = "ageRating.rating")
    GameDetailResponse toDetailResponse(Game game);
}
