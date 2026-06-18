package com.gamestore.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateDeveloperRequest {
    @NotBlank @Size(max = 100)
    private String name;
    private String description;
    private String websiteUrl;
    private String logoUrl;
    @Size(max = 50)
    private String country;
    private Integer foundedYear;
}
