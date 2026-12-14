package com.pac.backend.dto.card;

public record MachineCardDTO(
    Long id,
    String name,
    BatchCardDTO batch,
    FormatCardDTO conversionFormat,
    boolean enabled
) {}
