package com.pac.backend.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity 
@Table(name = "machine")
public class Machine {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "production_site_id", nullable = false)
    private ProductionSite productionSite;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "conversion_format_id", nullable = true)
    private ConversionFormat conversionFormat;

    @OneToOne(mappedBy = "machine", fetch = FetchType.LAZY)
    private MachineBatch machineBatch;

    @OneToOne(mappedBy = "machine", fetch = FetchType.LAZY)
    private MachineDirectoryConfig machineDirectoryConfig;

    @Column(name = "name", nullable = false, length = 150)
    @Size(max=150)
    @NotBlank 
    private String name;

    @Column(name = "initial_batch_number", nullable = false)
    @Min(0)
    private long initialBatchNumber = 0L;

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false) 
    private Instant updatedAt;

    protected Machine() {}

    public Machine(ProductionSite productionSite, ConversionFormat conversionFormat, String name) {
        this.productionSite = productionSite;
        this.conversionFormat = conversionFormat;
        this.name = name;
    }

    public Machine(ProductionSite productionSite, ConversionFormat conversionFormat, String name, long initialBatchNumber) {
        this.productionSite = productionSite;
        this.conversionFormat = conversionFormat;
        this.name = name;
        this.initialBatchNumber = initialBatchNumber;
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
    public ConversionFormat getConversionFormat() {
        return conversionFormat;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public Long getId() {
        return id;
    }
    public MachineBatch getMachineBatch() {
        return machineBatch;
    }
    public MachineDirectoryConfig getMachineDirectoryConfig() {
        return machineDirectoryConfig;
    }
    public long getInitialBatchNumber() {
        return initialBatchNumber;
    }
    public String getName() {
        return name;
    }
    public ProductionSite getProductionSite() {
        return productionSite;
    }
    public Instant getUpdatedAt() {
        return updatedAt;
    }
    public void setConversionFormat(ConversionFormat conversionFormat) {
        this.conversionFormat = conversionFormat;
    }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    public void setInitialBatchNumber(long initialBatchNumber) {
        this.initialBatchNumber = initialBatchNumber;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setProductionSite(ProductionSite productionSite) {
        this.productionSite = productionSite;
    }
}
