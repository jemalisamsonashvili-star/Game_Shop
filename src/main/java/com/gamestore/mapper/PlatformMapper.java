package com.gamestore.mapper;

import com.gamestore.dto.response.PlatformResponse;
import com.gamestore.entity.Platform;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PlatformMapper {
    PlatformResponse toResponse(Platform platform);
}
