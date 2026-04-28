package com.zero.savings.application.shared.base;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.zero.savings.domain.shared.base.Auditable;
import lombok.Getter;

import java.time.Instant;

@Getter
@JsonPropertyOrder({
        "createdAt",
        "updatedAt",
})
public final class AuditResponse {

    private final Instant createdAt;
    private final Instant updatedAt;

    private AuditResponse(Instant createdAt, Instant updatedAt) {
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static AuditResponse fromAuditable(Auditable auditable) {
        return new AuditResponse(auditable.getCreatedAt(), auditable.getUpdatedAt());
    }
}
