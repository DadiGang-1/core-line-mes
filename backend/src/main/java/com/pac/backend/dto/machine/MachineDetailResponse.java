package com.pac.backend.dto.machine;

public record MachineDetailResponse(
    Long id,
    Long productionSiteId,
    String name,
    long initialBatchNumber,
    Long conversionFormatId,
    boolean enabled
) {}