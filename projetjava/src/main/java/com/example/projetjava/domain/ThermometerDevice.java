package com.example.projetjava.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
public class ThermometerDevice extends Device {
    private EventTypeThermometer type;
    public ThermometerDevice(){}


    //j'appelle construteur et je rajoute type pour le thermometre
    public ThermometerDevice( String name, DeviceType deviceType, DeviceStatus status, float parameter1, float measurement1, LocalDate installationDate, EventTypeThermometer type) {
        super( name,  deviceType,  status,  parameter1,  measurement1,  installationDate);
        this.set_Type(type);
    }
    public void set_Type(EventTypeThermometer type) {
        this.type = type;
    }

    public EventTypeThermometer getType() {
        return type;
    }
}
