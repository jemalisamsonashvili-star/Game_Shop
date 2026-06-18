package com.gamestore.controller;

import com.gamestore.dto.response.PlatformResponse;
import com.gamestore.service.PlatformService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platforms")
@RequiredArgsConstructor
@Tag(name = "Platforms", description = "Platform management")
public class PlatformController {

    private final PlatformService platformService;

    @GetMapping
    @Operation(summary = "List all platforms")
    public ResponseEntity<List<PlatformResponse>> getAllPlatforms() {
        return ResponseEntity.ok(platformService.getAllPlatforms());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create platform")
    public ResponseEntity<PlatformResponse> createPlatform(@RequestParam String name) {
        return ResponseEntity.status(HttpStatus.CREATED).body(platformService.createPlatform(name));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete platform")
    public ResponseEntity<Void> deletePlatform(@PathVariable Long id) {
        platformService.deletePlatform(id);
        return ResponseEntity.noContent().build();
    }
}
