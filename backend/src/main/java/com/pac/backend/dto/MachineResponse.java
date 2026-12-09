package com.pac.backend.dto;

public record MachineResponse(
    Long id, 
    String name,
    MachineBatchResponse machineBatchResponse, 
    ConversionFormatResponse conversionFormatResponse,
    MachineDirectoryConfigResponse machineDirectoryConfigResponse,
    boolean enabled
) {}
