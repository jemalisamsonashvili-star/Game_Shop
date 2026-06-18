package com.gamestore.controller;

import com.gamestore.dto.request.CreatePublisherRequest;
import com.gamestore.dto.response.GameResponse;
import com.gamestore.dto.response.PagedResponse;
import com.gamestore.dto.response.PublisherResponse;
import com.gamestore.service.PublisherService;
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
@RequestMapping("/api/publishers")
@RequiredArgsConstructor
@Tag(name = "Publishers", description = "Publisher management")
public class PublisherController {

    private final PublisherService publisherService;

    @GetMapping
    @Operation(summary = "List all publishers")
    public ResponseEntity<List<PublisherResponse>> getAllPublishers() {
        return ResponseEntity.ok(publisherService.getAllPublishers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get publisher by ID")
    public ResponseEntity<PublisherResponse> getPublisher(@PathVariable Long id) {
        return ResponseEntity.ok(publisherService.getPublisher(id));
    }

    @GetMapping("/{id}/games")
    @Operation(summary = "Get games by this publisher")
    public ResponseEntity<PagedResponse<GameResponse>> getGamesByPublisher(
            @PathVariable Long id, @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(publisherService.getGamesByPublisher(id, pageable));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create publisher")
    public ResponseEntity<PublisherResponse> createPublisher(@Valid @RequestBody CreatePublisherRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(publisherService.createPublisher(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update publisher")
    public ResponseEntity<PublisherResponse> updatePublisher(
            @PathVariable Long id, @Valid @RequestBody CreatePublisherRequest request) {
        return ResponseEntity.ok(publisherService.updatePublisher(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete publisher")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id) {
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }
}
