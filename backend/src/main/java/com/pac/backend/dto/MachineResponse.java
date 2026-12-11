package com.pac.backend.dto;

public record MachineResponse(
    Long id,
    Long productionSiteId,
    String name,
    long initialBatchNumber,
    MachineBatchResponse status,
    ConversionFormatResponse conversionFormat,
    MachineDirectoryConfigResponse directoryConfig,
    boolean enabled
) {
}
