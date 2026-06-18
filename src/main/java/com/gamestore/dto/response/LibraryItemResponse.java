package com.gamestore.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LibraryItemResponse {
    private Long id;
    private Long gameId;
    private Long dlcId;
    private String title;
    private String coverImageUrl;
    private LocalDateTime acquiredAt;
}
