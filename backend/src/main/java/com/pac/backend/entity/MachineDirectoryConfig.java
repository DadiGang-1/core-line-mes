package com.pac.backend.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "machine_directory_config")
public class MachineDirectoryConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "machine_id", nullable = false, unique = true)
    private Machine machine;

    @Column(name = "watch_directory", length = 1024)
    @Size(max = 1024)
    private String watchDirectory = null;

    @Column(name = "generation_directory", length = 1024)
    @Size(max = 1024)
    private String generationDirectory = null;

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @Column(name = "last_scan_at")
    private Instant lastScanAt = null;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public MachineDirectoryConfig() {}
    public MachineDirectoryConfig(Machine machine) {
        this.machine = machine;
    }
    public MachineDirectoryConfig(Machine machine, String watchDirectory, String generationDirectory) {
        this.machine = machine;
        this.watchDirectory = watchDirectory;
        this.generationDirectory = generationDirectory;
    }

    public void onScan() {
        Instant now = Instant.now();
        lastScanAt = now;
        updatedAt = now;
    }

    @PrePersist
    public void onCreation() {
        updatedAt = Instant.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = Instant.now();
    }

    public String getGenerationDirectory() {
        return generationDirectory;
    }
    public Long getId() {
        return id;
    }
    public Instant getLastScanAt() {
        return lastScanAt;
    }
    public Machine getMachine() {
        return machine;
    }
    public Instant getUpdatedAt() {
        return updatedAt;
    }
    public String getWatchDirectory() {
        return watchDirectory;
    }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    public void setGenerationDirectory(String generationDirectory) {
        this.generationDirectory = generationDirectory;
    }
    public void setMachine(Machine machine) {
        this.machine = machine;
    }
    public void setWatchDirectory(String watchDirectory) {
        if(generationDirectory == null) {
            return;
        }
        this.watchDirectory = watchDirectory;
    }
    public boolean isEnabled() {
        return enabled;
    }
}
