package com.pac.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pac.backend.dto.ProductionSiteResponse;
import com.pac.backend.service.ProductionSiteService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/production-sites")
public class ProductionSiteController {
    
    private final ProductionSiteService productionSiteService;

    public ProductionSiteController(ProductionSiteService productionSiteService) {
        this.productionSiteService = productionSiteService;
    }

    @GetMapping
    public List<ProductionSiteResponse> getProductionSites() {
        return productionSiteService.getProductionSiteList();
    }
    
    @PostMapping("/api/production-sites")
    public String postMethodName(@RequestBody String entity) {
        //TODO: process POST request
        
        return entity;
    }
    
}
