package com.gamestore.mapper;

import com.gamestore.dto.response.LibraryItemResponse;
import com.gamestore.entity.Library;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LibraryMapper {

    @Mapping(target = "gameId", source = "game.id")
    @Mapping(target = "dlcId", source = "dlc.id")
    @Mapping(target = "title", expression = "java(library.getGame() != null ? library.getGame().getTitle() : library.getDlc().getTitle())")
    @Mapping(target = "coverImageUrl", expression = "java(library.getGame() != null ? library.getGame().getCoverImageUrl() : library.getDlc().getCoverImageUrl())")
    LibraryItemResponse toItemResponse(Library library);
}
