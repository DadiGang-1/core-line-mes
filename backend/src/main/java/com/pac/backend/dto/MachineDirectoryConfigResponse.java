package com.pac.backend.dto;

public record MachineDirectoryConfigResponse(
    Long id,
    String watchDirectory,
    String generationDirectory,
    boolean enabled
) {
}
