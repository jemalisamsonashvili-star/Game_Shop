package com.gamestore.controller;

import com.gamestore.dto.response.LibraryItemResponse;
import com.gamestore.service.LibraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/library")
@RequiredArgsConstructor
@Tag(name = "Library", description = "User game library")
public class LibraryController {

    private final LibraryService libraryService;

    @GetMapping
    @Operation(summary = "Get current user's library")
    public ResponseEntity<List<LibraryItemResponse>> getLibrary() {
        return ResponseEntity.ok(libraryService.getLibrary());
    }

    @GetMapping("/has/{gameId}")
    @Operation(summary = "Check if user owns a specific game")
    public ResponseEntity<Boolean> hasGame(@PathVariable Long gameId) {
        return ResponseEntity.ok(libraryService.hasGame(gameId));
    }
}
