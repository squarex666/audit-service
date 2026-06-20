package com.audittrack.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditEventRequest {

    @NotBlank(message = "Action is required")
    private String action;

    private String userId;
    private String userEmail;
    private String details;
    private String ipAddress;
    private String userAgent;
    private String resourceId;
    private String metadata;
}