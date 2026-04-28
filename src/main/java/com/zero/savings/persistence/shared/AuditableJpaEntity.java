package com.zero.savings.persistence.shared;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@MappedSuperclass
@Getter
@Setter
public abstract class AuditableJpaEntity {

    public static final String COL_CREATED_AT = "created_at";
    public static final String COL_UPDATED_AT = "updated_at";

    @Column(name = COL_CREATED_AT, nullable = false, updatable = false)
    protected Instant createdAt;

    @Column(name = COL_UPDATED_AT, nullable = false)
    protected Instant updatedAt;
}
