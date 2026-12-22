package com.pac.backend.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pac.backend.entity.Machine;

@Repository
public interface MachineRepository extends JpaRepository<Machine, Long> {

    @EntityGraph(attributePaths = {
        "productionSite",
        "conversionFormat",
        "machineBatch",
        "machineDirectoryConfig"
    })
    List<Machine> findAllByOrderByNameAsc();

    @EntityGraph(attributePaths = {
        "productionSite",
        "conversionFormat",
        "machineBatch",
        "machineDirectoryConfig"
    })
    List<Machine> findAllByProductionSite_IdIn(Collection<Long> productionSiteIds);

    @EntityGraph(attributePaths = {
        "productionSite",
        "conversionFormat",
        "machineBatch"
    })
    List<Machine> findAll();

}
