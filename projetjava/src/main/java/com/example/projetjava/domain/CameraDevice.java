package com.example.projetjava.domain;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity 
public class CameraDevice extends Device {
        public CameraDevice(long id, String name, DeviceType deviceType, DeviceStatus status, float parameter1, float measurement1, LocalDate installationDate) {
        super( id,  name,  deviceType,  status,  parameter1,  measurement1,  installationDate);
    }
}
