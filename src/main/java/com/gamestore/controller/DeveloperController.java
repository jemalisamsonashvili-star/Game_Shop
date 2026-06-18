package com.gamestore.controller;

import com.gamestore.dto.request.CreateDeveloperRequest;
import com.gamestore.dto.response.DeveloperResponse;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.service.DeveloperService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/developers")
@RequiredArgsConstructor
@Tag(name = "Developers", description = "Developer management")
public class DeveloperController {

    private final DeveloperService developerService;

    @GetMapping
    @Operation(summary = "List all developers")
    public ResponseEntity<List<DeveloperResponse>> getAllDevelopers() {
        return ResponseEntity.ok(developerService.getAllDevelopers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get developer by ID")
    public ResponseEntity<DeveloperResponse> getDeveloper(@PathVariable Long id) {
        return ResponseEntity.ok(developerService.getDeveloper(id));
    }

    @GetMapping("/{id}/games")
    @Operation(summary = "Get games by this developer")
    public ResponseEntity<PagedResponse<GameResponse>> getGamesByDeveloper(
            @PathVariable Long id, @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(developerService.getGamesByDeveloper(id, pageable));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create developer")
    public ResponseEntity<DeveloperResponse> createDeveloper(@Valid @RequestBody CreateDeveloperRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(developerService.createDeveloper(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update developer")
    public ResponseEntity<DeveloperResponse> updateDeveloper(
            @PathVariable Long id, @Valid @RequestBody CreateDeveloperRequest request) {
        return ResponseEntity.ok(developerService.updateDeveloper(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete developer")
    public ResponseEntity<Void> deleteDeveloper(@PathVariable Long id) {
        developerService.deleteDeveloper(id);
        return ResponseEntity.noContent().build();
    }
}
