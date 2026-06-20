package com.audittrack.service;

import com.audittrack.dto.AuditEventRequest;
import com.audittrack.model.AuditEvent;
import com.audittrack.repository.AuditEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditService {

    private final AuditEventRepository repository;

    public AuditEvent createEvent(AuditEventRequest request) {
        log.info("Creating event: {}", request.getAction());

        AuditEvent event = AuditEvent.builder()
                .action(request.getAction())
                .userId(request.getUserId())
                .userEmail(request.getUserEmail())
                .details(request.getDetails())
                .ipAddress(request.getIpAddress())
                .userAgent(request.getUserAgent())
                .resourceId(request.getResourceId())
                .metadata(request.getMetadata())
                .build();

        AuditEvent saved = repository.save(event);
        log.info("Event saved with ID: {}", saved.getId());
        return saved;
    }

    public Page<AuditEvent> findEvents(String userId, String action, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        if (userId != null && !userId.isEmpty()) {
            return repository.findByUserId(userId, pageable);
        }
        if (action != null && !action.isEmpty()) {
            return repository.findByAction(action, pageable);
        }
        return repository.findAll(pageable);
    }
}