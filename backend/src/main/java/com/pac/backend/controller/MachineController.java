package com.pac.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pac.backend.dto.MachineResponse;
import com.pac.backend.dto.card.MachineCardDTO;
import com.pac.backend.service.MachineService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api/machines")
public class MachineController {
    
    private final MachineService machineService;

    public MachineController(MachineService machineService) {
        this.machineService = machineService;
    }

    @GetMapping
    public List<MachineResponse> getMachines() {
        return machineService.getMachines();
    }

    @GetMapping("/all")
    public List<MachineCardDTO> getAllMachines() {
        return machineService.getAllMachine();
    }
    
    
}
