package com.pac.backend.service;

import org.springframework.stereotype.Service;

import com.pac.backend.repository.AppStateRepository;
import org.springframework.transaction.annotation.Transactional;

@Service 
public class AppStateService {
    private static final byte COUNTER_ROW_ID = 1;

    private final AppStateRepository appStateRepository;

    public AppStateService(AppStateRepository appStateRepository) {
        this.appStateRepository = appStateRepository;
    }

    @Transactional 
    public int incrementValue() {
        int updatedRows = appStateRepository.incrementCounter(COUNTER_ROW_ID);

        if (updatedRows != 1) {
            throw new IllegalStateException("La ligne du compteur est absente.");
        }

        return appStateRepository.findById(COUNTER_ROW_ID)
                .orElseThrow(() -> new IllegalStateException("La ligne du compteur est absente."))
                .getCounterValue();
    }

    @Transactional(readOnly = true)
    public int getValue() {
        return appStateRepository.findById(COUNTER_ROW_ID)
            .orElseThrow(() -> new IllegalStateException("La ligne du compteur est absente."))
            .getCounterValue();
    }

    @Transactional 
    public int decrementValue() {
        int updatedRows = appStateRepository.decrementCounter(COUNTER_ROW_ID);

        if (updatedRows != 1) {
            throw new IllegalStateException("La ligne du compteur est absente.");
        }

        return appStateRepository.findById(COUNTER_ROW_ID)
                .orElseThrow(() -> new IllegalStateException("La ligne du compteur est absente."))
                .getCounterValue();
    }

    @Transactional 
    public int resetValue() {
        int updatedRows = appStateRepository.resetCounter(COUNTER_ROW_ID);

        if (updatedRows != 1) {
            throw new IllegalStateException("La ligne du compteur est absente.");
        }

        return appStateRepository.findById(COUNTER_ROW_ID)
                .orElseThrow(() -> new IllegalStateException("La ligne du compteur est absente."))
                .getCounterValue();
    }

    @Transactional 
    public int addValue(int value) {
        int updatedRows = appStateRepository.addCounter(COUNTER_ROW_ID, value);

        if (updatedRows != 1) {
            throw new IllegalStateException("La ligne du compteur est absente.");
        }

        return appStateRepository.findById(COUNTER_ROW_ID)
                .orElseThrow(() -> new IllegalStateException("La ligne du compteur est absente."))
                .getCounterValue();
    }

    @Transactional 
    public int subtractValue(int value) {
        int updatedRows = appStateRepository.subtractCounter(COUNTER_ROW_ID, value);

        if (updatedRows != 1) {
            throw new IllegalStateException("La ligne du compteur est absente.");
        }

        return appStateRepository.findById(COUNTER_ROW_ID)
                .orElseThrow(() -> new IllegalStateException("La ligne du compteur est absente."))
                .getCounterValue();
    }
}
