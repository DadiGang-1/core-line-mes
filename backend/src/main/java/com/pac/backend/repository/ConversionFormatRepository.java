package com.pac.backend.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.pac.backend.entity.ConversionFormat;

@Repository
public interface ConversionFormatRepository extends JpaRepository<ConversionFormat, Long>{
    
}
