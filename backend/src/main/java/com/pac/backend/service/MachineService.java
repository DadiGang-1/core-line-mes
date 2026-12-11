package com.pac.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pac.backend.dto.ConversionFormatResponse;
import com.pac.backend.dto.MachineBatchResponse;
import com.pac.backend.dto.MachineDirectoryConfigResponse;
import com.pac.backend.dto.MachineResponse;
import com.pac.backend.entity.ConversionFormat;
import com.pac.backend.entity.Machine;
import com.pac.backend.entity.MachineBatch;
import com.pac.backend.entity.MachineDirectoryConfig;
import com.pac.backend.repository.MachineRepository;

@Service
public class MachineService {
    
    private final MachineRepository machineRepository;
    
    public MachineService(MachineRepository machineRepository) {
        this.machineRepository = machineRepository;
    }

    @Transactional(readOnly = true)
    public List<MachineResponse> getMachines() {
        return machineRepository.findAllByOrderByNameAsc()
                .stream()
                .map(this::toMachineResponse)
                .toList();
    }

    private MachineResponse toMachineResponse(Machine machine) {
        return new MachineResponse(
                machine.getId(),
                machine.getProductionSite().getId(),
                machine.getName(),
                machine.getInitialBatchNumber(),
                toMachineBatchResponse(machine.getMachineBatch()),
                toConversionFormatResponse(machine.getConversionFormat()),
                toMachineDirectoryConfigResponse(machine.getMachineDirectoryConfig()),
                machine.isEnabled());
    }

    private MachineBatchResponse toMachineBatchResponse(MachineBatch batch) {
        if (batch == null) {
            return null;
        }

        return new MachineBatchResponse(
                batch.getId(),
                batch.getBatchNumber(),
                batch.getStatus().name(),
                batch.getOpenedAt(),
                batch.getClosedAt());
    }

    private ConversionFormatResponse toConversionFormatResponse(ConversionFormat format) {
        if (format == null) {
            return null;
        }

        return new ConversionFormatResponse(
                format.getId(),
                format.getFormatKey(),
                format.getVersion(),
                format.getInputExtension(),
                format.getOutputExtension(),
                format.isEnabled());
    }

    private MachineDirectoryConfigResponse toMachineDirectoryConfigResponse(
            MachineDirectoryConfig config) {
        if (config == null) {
            return null;
        }

        return new MachineDirectoryConfigResponse(
                config.getId(),
                config.getWatchDirectory(),
                config.getGenerationDirectory(),
                config.isEnabled());
    }
}
