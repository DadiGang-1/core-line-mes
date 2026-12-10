package com.pac.backend.dto;

public record MachineResponse(
    Long id, 
    String name,
    MachineBatchResponse status, 
    ConversionFormatResponse conversionFormat,
    MachineDirectoryConfigResponse directoryConfig,
    boolean enabled
) {}
