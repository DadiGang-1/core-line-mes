package com.pac.backend.dto;

import java.util.List;

public record ProductionSiteResponse(
    Long id,
    String name,
    List<MachineResponse> machines
) {
    public ProductionSiteResponse {
        machines = List.copyOf(machines);
    }
}
