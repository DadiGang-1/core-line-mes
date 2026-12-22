package com.pac.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pac.backend.dto.MachineResponse;
import com.pac.backend.dto.machine.MachineCardDTO;
import com.pac.backend.dto.machine.MachineCreateRequest;
import com.pac.backend.dto.machine.MachineDetailResponse;
import com.pac.backend.service.MachineService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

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
    
    @GetMapping("/{id}")
    public MachineDetailResponse findById(@PathVariable Long id) {
        return machineService.getMachineDetail(id);
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MachineDetailResponse createMachine(
            @Valid @RequestBody MachineCreateRequest request) {
        return machineService.createMachine(request);
    }
    
}
