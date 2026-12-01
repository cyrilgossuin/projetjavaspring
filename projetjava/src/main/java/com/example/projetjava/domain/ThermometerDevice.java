package com.example.projetjava.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ThermometerDevice extends Device {

    public ThermometerDevice( String name, DeviceType deviceType, DeviceStatus status, float parameter1, float measurement1, LocalDate installationDate) {
        super( name,  deviceType,  status,  parameter1,  measurement1,  installationDate);
    }
}
