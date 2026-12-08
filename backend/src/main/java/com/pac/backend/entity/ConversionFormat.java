package com.pac.backend.entity;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(
    name = "conversion_format",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_conversion_format_key_version",
        columnNames = {"format_key", "version"}
    )
)
public class ConversionFormat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "format_key", nullable = false, length = 100)
    @Size(max = 100)
    @NotBlank
    private String formatKey;

    @Column(name = "name", nullable = false, length = 150)
    @Size(max = 150)
    @NotBlank
    private String name;

    @Column(name = "version", nullable = false)
    @Min(1)
    private int version;

    @Column(name = "input_extension", nullable = false, length = 20)
    @NotBlank
    @Pattern(regexp = "^\\.[A-Za-z0-9][A-Za-z0-9._-]{0,18}$")
    private String inputExtension;

    @Column(name = "output_extension", nullable = false, length = 20)
    @NotBlank
    @Pattern(regexp = "^\\.[A-Za-z0-9][A-Za-z0-9._-]{0,18}$")
    private String outputExtension;

    @Column(name = "handler_key", nullable = false, length = 150)
    @Size(max = 150)
    @NotBlank
    private String handlerKey;

    @Column(name = "handler_version", nullable = false, length = 50)
    @Size(max = 50)
    @NotBlank
    private String handlerVersion;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "settings_json", nullable = false)
    private Map<String, Object> settingsJson = new HashMap<>();

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public ConversionFormat() {}

    public ConversionFormat(
            String formatKey,
            String name,
            int version,
            String inputExtension,
            String outputExtension,
            String handlerKey,
            String handlerVersion) {
        this.formatKey = formatKey;
        this.name = name;
        this.version = version;
        this.inputExtension = inputExtension;
        this.outputExtension = outputExtension;
        this.handlerKey = handlerKey;
        this.handlerVersion = handlerVersion;
    }

    @PrePersist
    public void onCreation() {
        createdAt = Instant.now();
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setFormatKey(String formatKey) {
        this.formatKey = formatKey;
    }

    public void setHandlerKey(String handlerKey) {
        this.handlerKey = handlerKey;
    }

    public void setHandlerVersion(String handlerVersion) {
        this.handlerVersion = handlerVersion;
    }

    public void setInputExtension(String inputExtension) {
        this.inputExtension = inputExtension;
    }

    public void setOutputExtension(String outputExtension) {
        this.outputExtension = outputExtension;
    }

    public void setSettingsJson(Map<String, Object> settingsJson) {
        this.settingsJson = Objects.requireNonNull(settingsJson, "settingsJson");
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getName() {
        return name;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getFormatKey() {
        return formatKey;
    }

    public String getHandlerKey() {
        return handlerKey;
    }

    public String getHandlerVersion() {
        return handlerVersion;
    }

    public Long getId() {
        return id;
    }

    public String getInputExtension() {
        return inputExtension;
    }

    public String getOutputExtension() {
        return outputExtension;
    }

    public Map<String, Object> getSettingsJson() {
        return settingsJson;
    }

    public int getVersion() {
        return version;
    }

    public boolean isEnabled() {
        return enabled;
    }
}
