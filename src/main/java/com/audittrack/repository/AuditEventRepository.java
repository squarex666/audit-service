package com.audittrack.repository;

import com.audittrack.model.AuditEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditEventRepository extends JpaRepository<AuditEvent, Long> {

    Page<AuditEvent> findByUserId(String userId, Pageable pageable);
    Page<AuditEvent> findByAction(String action, Pageable pageable);
}