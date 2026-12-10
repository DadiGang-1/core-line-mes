package com.pac.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pac.backend.dto.ProductionSiteResponse;
import com.pac.backend.service.ProductionSiteService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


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
    
}
