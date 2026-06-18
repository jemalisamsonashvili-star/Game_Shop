package com.gamestore.mapper;

import com.gamestore.dto.response.DlcResponse;
import com.gamestore.entity.Dlc;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DlcMapper {

    @Mapping(target = "baseGameId", source = "baseGame.id")
    DlcResponse toResponse(Dlc dlc);
}
