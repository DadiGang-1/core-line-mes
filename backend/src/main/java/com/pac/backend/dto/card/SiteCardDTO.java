package com.pac.backend.dto.card;

import java.util.List;

import com.pac.backend.dto.machine.MachineCardDTO;

public record SiteCardDTO(
    Long id,
    String name,
    List<MachineCardDTO> machines
) {
    public SiteCardDTO {
        machines = List.copyOf(machines);
    }
}