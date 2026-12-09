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
import jakarta.persistence.OneToOne;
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

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "machine_id", nullable = false, unique = true)
    private Machine machine;

    @Column(name = "batch_number")
    @Min(0)
    private Long batchNumber = 0L;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private Status status = Status.PAUSED;

    @Column(name = "opened_at")
    private Instant openedAt;

    @Column(name = "closed_at")
    private Instant closedAt;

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

    private void closeStatus() {
        Instant now = Instant.now();
        closedAt = now;
        updatedAt = now;
    }

    @PrePersist
    public void initializeUpdatedAt() {
        updatedAt = Instant.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = Instant.now();
    }

    public Long getBatchNumber() {
        return batchNumber;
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
    public Instant getClosedAt() {
        return closedAt;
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
    public void setClosedAt(Instant closedAt) {
        this.closedAt = closedAt;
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
        if (this.status != Status.CLOSED && status == Status.CLOSED) {
            closeStatus();
        }
        this.status = status;
    }
}
