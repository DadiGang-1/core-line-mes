package com.pac.backend.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity 
@Table(name = "production_site")
public class ProductionSite {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 150)
    @Size(max=150)
    @NotBlank
    private String name;

    @Column(name = "address", length = 255)
    @Size(max=255)
    private String address;

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false) 
    private Instant updatedAt;

    protected ProductionSite() {}
    
    public ProductionSite(String name) {
        this.name = name;
        this.address = null;
    }

    public ProductionSite(String name, String address) {
        this.name = name;
        this.address = address;
    }

    @PrePersist
    public void onCreation() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    public void onUpdate() {
        Instant now = Instant.now();
        updatedAt = now;
    }

    public boolean isEnabled() {
        return enabled;
    }
    public String getAddress() {
        return address;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Instant getUpdatedAt() {
        return updatedAt;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    public void setName(String name) {
        this.name = name;
    }
}
