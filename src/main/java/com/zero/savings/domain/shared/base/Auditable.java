package com.zero.savings.domain.shared.base;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public abstract class Auditable {

    protected Instant createdAt;
    protected Instant updatedAt;

    public void markCreated(Instant at) {
        this.createdAt = at;
        this.updatedAt = at;
    }

    public void markUpdated(Instant at) {
        this.updatedAt = at;
    }
}
