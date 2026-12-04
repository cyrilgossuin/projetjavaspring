package com.example.projetjava.domain;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity 
public class CameraDevice extends Device {
    private EventTypeCamera type;

    public CameraDevice(){
        
    }
    //j'appelle construteur et je rajoute type pour la camera
    public CameraDevice( String name, DeviceType deviceType, DeviceStatus status, float parameter1, float measurement1, LocalDate installationDate, EventTypeCamera type) {
        super( name,  deviceType,  status,  parameter1,  measurement1,  installationDate);
        this.set_Type(type);
    }
    public void set_Type(EventTypeCamera type) {
        this.type = type;
    }
    public EventTypeCamera getType() {
        return type;
    }
}
