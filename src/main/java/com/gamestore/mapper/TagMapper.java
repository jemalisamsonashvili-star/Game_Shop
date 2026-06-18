package com.gamestore.mapper;

import com.gamestore.dto.response.TagResponse;
import com.gamestore.entity.Tag;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TagMapper {
    TagResponse toResponse(Tag tag);
}
