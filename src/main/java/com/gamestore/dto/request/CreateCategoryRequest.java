package com.gamestore.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateCategoryRequest {
    @NotBlank @Size(max = 50)
    private String name;

    @Size(max = 255)
    private String description;

    private Long parentId;
}
