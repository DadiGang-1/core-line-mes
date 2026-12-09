package com.pac.backend.dto;

import java.time.Instant;

public record MachineBatchResponse(
    Long id,
    Long batchNumber,
    String status,
    Instant openedAt,
    Instant closedAt
) {
}
