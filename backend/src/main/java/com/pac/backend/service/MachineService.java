package com.pac.backend.service;

import com.pac.backend.repository.ProductionSiteRepository;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.pac.backend.dto.ConversionFormatResponse;
import com.pac.backend.dto.MachineBatchResponse;
import com.pac.backend.dto.MachineDirectoryConfigResponse;
import com.pac.backend.dto.MachineResponse;
import com.pac.backend.dto.card.BatchCardDTO;
import com.pac.backend.dto.card.FormatCardDTO;
import com.pac.backend.dto.machine.MachineCardDTO;
import com.pac.backend.dto.machine.MachineCreateRequest;
import com.pac.backend.dto.machine.MachineDetailResponse;
import com.pac.backend.entity.ConversionFormat;
import com.pac.backend.entity.Machine;
import com.pac.backend.entity.MachineBatch;
import com.pac.backend.entity.MachineDirectoryConfig;
import com.pac.backend.entity.ProductionSite;
import com.pac.backend.repository.ConversionFormatRepository;
import com.pac.backend.repository.MachineRepository;

@Service
public class MachineService {
    
    private final ConversionFormatRepository conversionFormatRepository;
    private final ProductionSiteRepository productionSiteRepository;
    private final MachineRepository machineRepository;
    
    public MachineService(MachineRepository machineRepository, ProductionSiteRepository productionSiteRepository, ConversionFormatRepository conversionFormatRepository) {
        this.machineRepository = machineRepository;
        this.productionSiteRepository = productionSiteRepository;
        this.conversionFormatRepository = conversionFormatRepository;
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
                machine.getProductionSite() == null
                    ? null
                    : machine.getProductionSite().getId(),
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

    @Transactional(readOnly = true)
    public List<MachineCardDTO> getAllMachine() {
        return machineRepository.findAll()
                .stream()
                .map(this::toMachineCardDTO)
                .toList();
    }
    
    @Transactional(readOnly = true)
    public MachineDetailResponse getMachineDetail(Long id) {
        Machine machine = machineRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Machine " + id + " introuvable"
            )
        );

        return toMachineDetailResponse(machine);
    }

    @Transactional
    public MachineDetailResponse createMachine(MachineCreateRequest request) {
        ProductionSite productionSite = null;

        if (request.productionSiteId() != null) {
            productionSite = productionSiteRepository.findById(request.productionSiteId())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Site de production " + request.productionSiteId() + " introuvable"
                ));
        }

        ConversionFormat conversionFormat = null;

        if (request.conversionFormatId() != null) {
            conversionFormat = conversionFormatRepository.findById(request.conversionFormatId())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Format de conversion " + request.conversionFormatId() + " introuvable"
                ));
        }

        Machine machine = new Machine(
            productionSite,
            conversionFormat,
            request.name(),
            request.initialBatchNumber()
        );

        machine.setEnabled(request.enabled());

        Machine saved = machineRepository.save(machine);
        return toMachineDetailResponse(saved);
    }
  
    private MachineCardDTO toMachineCardDTO(Machine machine) {
        return new MachineCardDTO(
                machine.getId(),
                machine.getName(),
                toBatchCardDTO(machine.getMachineBatch()),
                toFormatCardDTO(machine.getConversionFormat()),
                machine.isEnabled());
    }

    private BatchCardDTO toBatchCardDTO(MachineBatch batch) {
        if (batch == null) {
            return null;
        }

        return new BatchCardDTO(
                batch.getBatchNumber(),
                batch.getStatus().name(),
                batch.getClosedAt());
    }

    private FormatCardDTO toFormatCardDTO(ConversionFormat format) {
        if (format == null) {
            return null;
        }

        return new FormatCardDTO(
                format.getFormatKey(),
                format.getVersion(),
                format.getOutputExtension(),
                format.isEnabled());
    }

    private MachineDetailResponse toMachineDetailResponse(Machine machine) {
        return new MachineDetailResponse(
            machine.getId(),
            machine.getProductionSite() == null
                ? null
                : machine.getProductionSite().getId(),
            machine.getName(),
            machine.getInitialBatchNumber(),
            machine.getConversionFormat() == null
                ? null
                : machine.getConversionFormat().getId(),
            machine.isEnabled()
        );
    }
}
