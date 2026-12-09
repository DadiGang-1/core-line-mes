package com.pac.backend.dto;

public record ConversionFormatResponse(
    Long id,
    String formatKey,
    int version,
    String inputExtension,
    String outputExtension,
    boolean enabled
) {
}
