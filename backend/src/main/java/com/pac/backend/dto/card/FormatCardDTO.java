package com.pac.backend.dto.card;

public record FormatCardDTO(
    String formatKey,
    int version,
    String outputExtension,
    boolean enabled
) {
    
}
