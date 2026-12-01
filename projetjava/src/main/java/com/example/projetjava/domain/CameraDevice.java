package com.example.projetjava.domain;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity 
public class CameraDevice extends Device {
    private LocalDateTime installationDate;
    private double parameter1;
    private double mesurement1;
}
