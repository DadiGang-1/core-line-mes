package com.pac.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.pac.backend.entity.Machine;
import com.pac.backend.entity.ProductionSite;
import com.pac.backend.repository.MachineRepository;

class MachineServiceTest {

    @Test
    void returnsMachinesAsResponseDtos() {
        MachineRepository machineRepository = mock(MachineRepository.class);
        MachineService service = new MachineService(machineRepository, null, null);

        ProductionSite productionSite = mock(ProductionSite.class);
        when(productionSite.getId()).thenReturn(1L);

        Machine machine = mock(Machine.class);
        when(machine.getId()).thenReturn(10L);
        when(machine.getProductionSite()).thenReturn(productionSite);
        when(machine.getName()).thenReturn("Machine 1");
        when(machine.getInitialBatchNumber()).thenReturn(100L);
        when(machine.isEnabled()).thenReturn(true);

        when(machineRepository.findAllByOrderByNameAsc()).thenReturn(List.of(machine));

        var responses = service.getMachines();

        assertEquals(1, responses.size());
        assertEquals(10L, responses.get(0).id());
        assertEquals(1L, responses.get(0).productionSiteId());
        assertEquals("Machine 1", responses.get(0).name());
        assertEquals(100L, responses.get(0).initialBatchNumber());
        assertNull(responses.get(0).status());
        assertNull(responses.get(0).conversionFormat());
        assertNull(responses.get(0).directoryConfig());
        assertEquals(true, responses.get(0).enabled());
    }
}
