package com.gamestore.dto.response;

import lombok.Data;

@Data
public class DeveloperResponse {
    private Long id;
    private String name;
    private String description;
    private String websiteUrl;
    private String logoUrl;
    private String country;
    private Integer foundedYear;
}
