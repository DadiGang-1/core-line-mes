package com.pac.backend.dto.machine;

import com.pac.backend.dto.card.BatchCardDTO;
import com.pac.backend.dto.card.FormatCardDTO;

public record MachineCardDTO(
    Long id,
    String name,
    BatchCardDTO batch,
    FormatCardDTO conversionFormat,
    boolean enabled
) {}
