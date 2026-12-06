package com.labnexus.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "audit_logs")
public class AuditLog extends BaseEntity {
    @Column(nullable = false)
    private String action;

    @Column(nullable = false)
    private String entityName;

    private String entityId;

    private String performedBy;

    @Column(length = 4000)
    private String details;

    @Column(nullable = false)
    private Instant occurredAt = Instant.now();
}
