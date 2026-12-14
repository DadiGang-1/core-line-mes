package com.pac.backend.dto.card;

import java.time.Instant;

public record BatchCardDTO(
    Long batchNumber,
    String status,
    Instant closedAt
) {
    
}
