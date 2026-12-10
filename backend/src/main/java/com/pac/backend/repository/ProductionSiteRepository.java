package com.pac.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pac.backend.entity.ProductionSite;

import java.util.List;

@Repository
public interface ProductionSiteRepository extends JpaRepository<ProductionSite, Long> {
    //List<ProductionSite> findAll();
    List<ProductionSite> findAllByOrderByNameAsc();
}