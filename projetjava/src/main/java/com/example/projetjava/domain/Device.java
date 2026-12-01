package com.example.projetjava.domain;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.projetjava.visitor.DeviceVisitor;

import jakarta.persistence.*;
@Entity
public class Device {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private long id;


    private String name;

    @Enumerated(EnumType.STRING)
    private DeviceType deviceType;

    @Enumerated(EnumType.STRING)
    private DeviceStatus status;


    private LocalDate installationDate;
    private float parameter1;
    private float measurement1;

    public Device(){ /// equivalent du new


    }
    public Device(long id, String name, DeviceType deviceType, DeviceStatus status, float parameter1, float measurement1, LocalDate installationDate){
        this.id=id;
        this.name=name;
        this.deviceType=deviceType;
        this.status=status;
        this.parameter1=parameter1;
        this.measurement1=measurement1;
        }
    public void accept(DeviceVisitor visitor) {
    visitor.visit(this);
}
public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public DeviceType getDeviceType() {
        return deviceType;
    }

    public DeviceStatus getStatus() {
        return status;
    }

    public LocalDate getInstallationDate() {
        return installationDate;
    }

    public double getParameter1() {
        return parameter1;
    }

    public double getMeasurement1() {
        return measurement1;
    }










}
