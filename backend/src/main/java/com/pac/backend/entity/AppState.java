package com.pac.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "app_state")
public class AppState {
    
    @Id 
    private Long id;

    @Column(name = "counter_value", nullable = false)
    private int counterValue;

    protected AppState() {}

    public Long getId() {
        return id;
    }
    public int getCounterValue() {
        return counterValue;
    }
    public void setCounterValue(int counterValue) {
        this.counterValue = counterValue;
    }
}
