package com.pac.backend.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pac.backend.dto.ConversionFormatResponse;
import com.pac.backend.dto.MachineBatchResponse;
import com.pac.backend.dto.MachineDirectoryConfigResponse;
import com.pac.backend.dto.MachineResponse;
import com.pac.backend.dto.ProductionSiteResponse;
import com.pac.backend.entity.ConversionFormat;
import com.pac.backend.entity.Machine;
import com.pac.backend.entity.MachineBatch;
import com.pac.backend.entity.MachineDirectoryConfig;
import com.pac.backend.entity.ProductionSite;
import com.pac.backend.repository.MachineRepository;
import com.pac.backend.repository.ProductionSiteRepository;

@Service
public class ProductionSiteService {

    private final ProductionSiteRepository productionSiteRepository;
    private final MachineRepository machineRepository;

    public ProductionSiteService(
            ProductionSiteRepository productionSiteRepository,
            MachineRepository machineRepository) {
        this.productionSiteRepository = productionSiteRepository;
        this.machineRepository = machineRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductionSiteResponse> getProductionSiteList() {
        List<ProductionSite> productionSites = productionSiteRepository.findAllByOrderByNameAsc();
        
        if (productionSites.isEmpty()) {
            return List.of();
        }

        List<Long> productionSiteIds = productionSites.stream()
                .map(ProductionSite::getId)
                .toList();

        Map<Long, List<Machine>> machinesBySiteId = machineRepository
                .findAllByProductionSite_IdIn(productionSiteIds)
                .stream()
                .collect(Collectors.groupingBy(machine -> machine.getProductionSite().getId()));

        return productionSites.stream()
                .map(site -> new ProductionSiteResponse(
                        site.getId(),
                        site.getName(),
                        machinesBySiteId.getOrDefault(site.getId(), List.of())
                                .stream()
                                .map(this::toMachineResponse)
                                .toList()))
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
