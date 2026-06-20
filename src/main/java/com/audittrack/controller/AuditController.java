package com.audittrack.controller;

import com.audittrack.dto.AuditEventRequest;
import com.audittrack.model.AuditEvent;
import com.audittrack.service.AuditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Tag(name = "Audit Events", description = "API для аудита")
public class AuditController {

    private final AuditService auditService;

    @PostMapping
    @Operation(summary = "Создать событие")
    public ResponseEntity<AuditEvent> createEvent(
            @RequestBody @Valid AuditEventRequest request
    ) {
        AuditEvent saved = auditService.createEvent(request);
        return ResponseEntity
                .created(URI.create("/api/v1/events/" + saved.getId()))
                .body(saved);
    }

    @GetMapping
    @Operation(summary = "Получить события")
    public ResponseEntity<Page<AuditEvent>> getEvents(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String action,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return ResponseEntity.ok(auditService.findEvents(userId, action, page, size));
    }
}