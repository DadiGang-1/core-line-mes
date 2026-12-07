package com.pac.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

@Entity 
@Table(name = "machine_rotation_config")
public class MachineRotationConfig {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "machine_id", nullable = false, unique = true)
    private Machine machine;

    @Column(name = "traverse")
    private Boolean traverse = false;

    @Column(name = "meneau")
    private Boolean meneau = false;

    @Column(name = "side_3")
    private Boolean side3 = false;

    @Column(name = "side_4")
    private Boolean side4 = false;

    @Column(name = "f1")
    private Boolean f1 = false;

    @Column(name = "f2")
    private Boolean f2 = false;

    @Column(name = "f4")
    private Boolean f4 = false;

    @Column(name = "output_code", length = 5)
    @Size(max=5)
    private String outputCode;
    
    @Column(name = "processing_condition", length = 7)
    @Size(max=7)
    private String processingCondition;

    public MachineRotationConfig() {}
    public MachineRotationConfig(Machine machine) {
        this.machine = machine;
    }

    public void setF1(boolean f1) {
        this.f1 = f1;
    }
    public void setF2(boolean f2) {
        this.f2 = f2;
    }
    public void setF4(boolean f4) {
        this.f4 = f4;
    }
    public void setMachine(Machine machine) {
        this.machine = machine;
    }
    public void setMeneau(boolean meneau) {
        this.meneau = meneau;
    }
    public void setTraverse(boolean traverse) {
        this.traverse = traverse;
    }
    public void setOutputCode(String outputCode) {
        this.outputCode = outputCode;
    }
    public void setProcessingCondition(String processingCondition) {
        this.processingCondition = processingCondition;
    }
    public void setSide3(boolean side3) {
        this.side3 = side3;
    }
    public void setSide4(boolean side4) {
        this.side4 = side4;
    }
    public Long getId() {
        return id;
    }
    public Machine getMachine() {
        return machine;
    }
    public String getOutputCode() {
        return outputCode;
    }
    public String getProcessingCondition() {
        return processingCondition;
    }
    public boolean isF1() {
        return f1;
    }
    public boolean isF2() {
        return f2;
    }
    public boolean isF4() {
        return f4;
    }
    public boolean isMeneau() {
        return meneau;
    }
    public boolean isSide3() {
        return side3;
    }
    public boolean isSide4() {
        return side4;
    }
    public boolean isTraverse() {
        return traverse;
    }
}
