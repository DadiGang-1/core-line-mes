package com.pac.backend.entity;

import java.time.Instant;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;

@Entity
@Table(name = "machine_batch")
public class MachineBatch {

    public enum Status {
        RUNNING,
        PAUSED,
        STOPPED,
        CLOSED
    }

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "machine_id", nullable = false)
    private Machine machine;

    @Column(name = "batch_number")
    @Min(0)
    private Long batchNumber = 0L;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private Status status = Status.RUNNING;

    @Column(name = "opened_at", nullable = false)
    private Instant openedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false) 
    private Instant updatedAt;

    public MachineBatch() {}

    public MachineBatch(Machine machine) {
        this.machine = machine;
    }

    public MachineBatch(Machine machine, Long batchNumber) {
        this.machine = machine;
        this.batchNumber = batchNumber;
    }

    private void openStatus() {
        Instant now = Instant.now();
        openedAt = now;
        updatedAt = now;
    }

    @PrePersist
    public void onCreation() {
        Instant now = Instant.now();
        createdAt = now;
        if (openedAt == null) {
            openedAt = now;
        }
        updatedAt = now;
    }

    @PreUpdate
    public void onUpdate() {
        Instant now = Instant.now();
        updatedAt = now;
    }

    public Long getBatchNumber() {
        return batchNumber;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public Long getId() {
        return id;
    }
    public Machine getMachine() {
        return machine;
    }
    public Instant getOpenedAt() {
        return openedAt;
    }
    public Status getStatus() {
        return status;
    }
    public Instant getUpdatedAt() {
        return updatedAt;
    }
    public void setBatchNumber(Long batchNumber) {
        this.batchNumber = batchNumber;
    }
    public void setMachine(Machine machine) {
        this.machine = machine;
    }
    public void setOpenedAt(Instant openedAt) {
        this.openedAt = openedAt;
    }
    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
    public void setStatus(Status status) {
        Objects.requireNonNull(status, "status");
        if (this.status != Status.RUNNING && status == Status.RUNNING) {
            openStatus();
        }
        this.status = status;
    }
}
