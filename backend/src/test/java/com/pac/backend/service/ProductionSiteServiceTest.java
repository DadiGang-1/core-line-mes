package com.pac.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.pac.backend.entity.Machine;
import com.pac.backend.entity.ProductionSite;
import com.pac.backend.repository.MachineRepository;
import com.pac.backend.repository.ProductionSiteRepository;

class ProductionSiteServiceTest {

    @Test
    void returnsSitesWithTheirMachinesAndKeepsSitesWithoutMachines() {
        ProductionSiteRepository productionSiteRepository = mock(ProductionSiteRepository.class);
        MachineRepository machineRepository = mock(MachineRepository.class);
        ProductionSiteService service = new ProductionSiteService(
                productionSiteRepository,
                machineRepository);

        ProductionSite siteWithMachine = mock(ProductionSite.class);
        when(siteWithMachine.getId()).thenReturn(1L);
        when(siteWithMachine.getName()).thenReturn("Site 1");

        ProductionSite siteWithoutMachines = mock(ProductionSite.class);
        when(siteWithoutMachines.getId()).thenReturn(2L);
        when(siteWithoutMachines.getName()).thenReturn("Site 2");

        Machine machine = mock(Machine.class);
        when(machine.getId()).thenReturn(10L);
        when(machine.getName()).thenReturn("Machine 1");
        when(machine.isEnabled()).thenReturn(true);
        when(machine.getProductionSite()).thenReturn(siteWithMachine);

        when(productionSiteRepository.findAllByOrderByNameAsc())
        //when(productionSiteRepository.findAll())
                .thenReturn(List.of(siteWithMachine, siteWithoutMachines));
        when(machineRepository.findAllByProductionSite_IdIn(List.of(1L, 2L)))
                .thenReturn(List.of(machine));

        var responses = service.getProductionSiteList();

        assertEquals(2, responses.size());
        assertEquals(1, responses.get(0).machines().size());
        assertEquals("Machine 1", responses.get(0).machines().get(0).name());
        assertEquals(List.of(), responses.get(1).machines());
    }
}
