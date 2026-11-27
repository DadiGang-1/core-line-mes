package com.pac.backend.service;

import org.springframework.stereotype.Service;

import com.pac.backend.repository.AppStateRepository;
import org.springframework.transaction.annotation.Transactional;

@Service 
public class AppStateService {
    
    private final AppStateRepository appStateRepository;

    public AppStateService(AppStateRepository appStateRepository) {
        this.appStateRepository = appStateRepository;
    }

    @Transactional 
    public int incrementValue() {
        int updatedRows = appStateRepository.incrementCounter(1L);

        if (updatedRows != 1) {
            throw new IllegalStateException("La ligne du compteur est absente.");
        }

        return appStateRepository.findById(1L)
                .orElseThrow(() -> new IllegalStateException("La ligne du compteur est absente."))
                .getCounterValue();
    }

    @Transactional(readOnly = true)
    public int getValue() {
        return appStateRepository.findById(1L)
            .orElseThrow(() -> new IllegalStateException("La ligne du compteur est absente."))
            .getCounterValue();
    }
}
