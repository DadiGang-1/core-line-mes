package com.pac.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pac.backend.entity.AppState;

@Repository 
public interface AppStateRepository extends JpaRepository<AppState, Byte>{
    @Modifying
    @Query("UPDATE AppState a SET a.counterValue = a.counterValue + 1 WHERE a.id = :id")
    int incrementCounter(@Param("id") Byte id);
}
