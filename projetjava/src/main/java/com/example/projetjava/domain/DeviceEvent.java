package com.example.projetjava.domain;
import java.time.LocalDateTime;

public class DeviceEvent {
    long id;
    String eventType;
    LocalDateTime eventTimestamp;
    long deviceId;
    double value;
    String message;
}
