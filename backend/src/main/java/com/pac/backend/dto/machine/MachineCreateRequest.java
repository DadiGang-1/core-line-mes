package com.pac.backend.dto.machine;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MachineCreateRequest(
    Long productionSiteId,
    @NotBlank @Size(max = 150) String name,
    @Min(0) long initialBatchNumber,
    Long conversionFormatId,
    boolean enabled
) {}