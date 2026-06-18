package com.gamestore.service;

import com.gamestore.dto.response.LibraryItemResponse;

import java.util.List;

public interface LibraryService {
    List<LibraryItemResponse> getLibrary();
    boolean hasGame(Long gameId);
}
