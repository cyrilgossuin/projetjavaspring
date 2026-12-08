package com.example.projetjava.http;
import java.time.LocalDateTime;

//creation pour l'appelle dans la classe DeviceEventService, pour recuperer les infos du message recu par le controller
public record DeviceMessage(Long deviceId, double value, LocalDateTime timestamp, String type) {
    public DeviceMessage(Long deviceId, double value, LocalDateTime timestamp, String type) {
        if (deviceId == null) {
            throw new IllegalArgumentException("deviceId cannot be null");
        }
        if (timestamp == null) {
            throw new IllegalArgumentException("timestamp cannot be null");
        }
        this.deviceId = deviceId;
        this.value = value;
        this.timestamp = timestamp;
        this.type = type;
    }
}