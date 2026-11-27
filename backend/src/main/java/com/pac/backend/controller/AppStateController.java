package com.pac.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pac.backend.dto.CounterResponse;
import com.pac.backend.service.AppStateService;

@RestController 
@RequestMapping("/api/counter")
public class AppStateController {
    
    private final AppStateService appStateService;

    public AppStateController(AppStateService appStateService) {
        this.appStateService = appStateService;
    }

    @GetMapping
    public CounterResponse displayValue() {
        return new CounterResponse(appStateService.getValue());
    }

    @PostMapping("/increment")
    public CounterResponse incrementValue() {
        return new CounterResponse(appStateService.incrementValue());
    }
}
