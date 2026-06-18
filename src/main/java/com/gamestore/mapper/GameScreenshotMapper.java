package com.gamestore.mapper;

import com.gamestore.dto.response.GameScreenshotResponse;
import com.gamestore.entity.GameScreenshot;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GameScreenshotMapper {
    default String toResponse(GameScreenshot screenshot) {
        return screenshot.getImageUrl();
    }
}
