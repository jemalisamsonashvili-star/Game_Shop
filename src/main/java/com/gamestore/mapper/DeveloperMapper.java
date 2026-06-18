package com.gamestore.mapper;

import com.gamestore.dto.response.DeveloperResponse;
import com.gamestore.entity.Developer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DeveloperMapper {
    DeveloperResponse toResponse(Developer developer);
}
