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

    @Modifying
    @Query("UPDATE AppState a SET a.counterValue = a.counterValue - 1 WHERE a.id = :id")
    int decrementCounter(@Param("id") Byte id);

    @Modifying
    @Query("UPDATE AppState a SET a.counterValue = 0 WHERE a.id = :id")
    int resetCounter(@Param("id") Byte id);

    @Modifying
    @Query("UPDATE AppState a SET a.counterValue = a.counterValue + :value WHERE a.id = :id")
    int addCounter(@Param("id") Byte id, @Param("value") Integer value);

    @Modifying
    @Query("UPDATE AppState a SET a.counterValue = a.counterValue - :value WHERE a.id = :id")
    int subtractCounter(@Param("id") Byte id, @Param("value") Integer value);
}
