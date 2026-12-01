package com.pac.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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

    @PostMapping("/decrement")
    public CounterResponse decrementValue() {
        return new CounterResponse(appStateService.decrementValue());
    }

    @PostMapping("/reset")
    public CounterResponse resetValue() {
        return new CounterResponse(appStateService.resetValue());
    }

    @PostMapping("/add")
    public CounterResponse addValue(@RequestBody int value) {
        System.out.println("Adding value: " + value); // Debugging line
        return new CounterResponse(appStateService.addValue(value));
    }

    @PostMapping("/subtract")
    public CounterResponse subtractValue(@RequestBody int value) {
        System.out.println("Subtracting value: " + value); // Debugging line
        return new CounterResponse(appStateService.subtractValue(value));
    }
}
