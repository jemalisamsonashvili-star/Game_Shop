package com.gamestore.controller;

import com.gamestore.dto.request.CreateDlcRequest;
import com.gamestore.dto.response.DlcResponse;
import com.gamestore.service.DlcService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dlcs")
@RequiredArgsConstructor
@Tag(name = "DLCs", description = "DLC management")
public class DlcController {

    private final DlcService dlcService;

    @GetMapping("/game/{gameId}")
    @Operation(summary = "Get DLCs for a specific game")
    public ResponseEntity<List<DlcResponse>> getDlcsByGame(@PathVariable Long gameId) {
        return ResponseEntity.ok(dlcService.getDlcsByGameId(gameId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get DLC by ID")
    public ResponseEntity<DlcResponse> getDlc(@PathVariable Long id) {
        return ResponseEntity.ok(dlcService.getDlc(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create DLC")
    public ResponseEntity<DlcResponse> createDlc(@Valid @RequestBody CreateDlcRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dlcService.createDlc(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update DLC")
    public ResponseEntity<DlcResponse> updateDlc(
            @PathVariable Long id, @Valid @RequestBody CreateDlcRequest request) {
        return ResponseEntity.ok(dlcService.updateDlc(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete DLC")
    public ResponseEntity<Void> deleteDlc(@PathVariable Long id) {
        dlcService.deleteDlc(id);
        return ResponseEntity.noContent().build();
    }
}
