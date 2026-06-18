package com.gamestore.mapper;

import com.gamestore.dto.response.PublisherResponse;
import com.gamestore.entity.Publisher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PublisherMapper {
    PublisherResponse toResponse(Publisher publisher);
}
