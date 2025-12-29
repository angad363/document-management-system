package com.example.dms.persistence.entity;

import jakarta.persistence.Column;

import java.time.Instant;

public abstract class BaseEntity {
    @Column(name="created_at", nullable = false)
    protected Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    protected Instant updatedAt;

    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }
}
