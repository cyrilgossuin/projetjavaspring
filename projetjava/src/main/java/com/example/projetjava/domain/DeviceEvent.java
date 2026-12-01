package com.example.projetjava.domain;

import com.example.projetjava.visitor.DeviceVisitor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

//Evenement, il transporte des evenements, contient les infos de l'evenement (type, timestamp, deviceId, value, message)
@Entity
public class DeviceEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private EventTypeCamera cameraEventType;
    private EventTypeThermometer thermometerEventType;
    private LocalDateTime timestamp;
    private Long deviceId;
    private Double value;
    private String message;
    private EventTypeCamera type;

    public DeviceEvent() {
    }

    public DeviceEvent(EventTypeCamera eventType, LocalDateTime timestamp, Long deviceId, Double value, String message, EventTypeCamera type) {
        this.cameraEventType = cameraEventType;
        this.timestamp = timestamp;
        this.deviceId = deviceId;
        this.value = value;
        this.message = message;
        this.type = type;
    }

    public DeviceEvent(EventTypeThermometer thermometerEventType, LocalDateTime timestamp, Long deviceId, Double value, String message) {
        this.thermometerEventType = thermometerEventType;
        this.timestamp = timestamp;
        this.deviceId = deviceId;
        this.value = value;
        this.message = message;
    }

    public void accept(DeviceVisitor visitor) {
        visitor.visit(this);
    }

    public Long getId() {
        return id;
    }

    public EventTypeCamera getCameraEventType() {
        return cameraEventType;
    }

    public EventTypeThermometer getThermometerEventType() {
        return thermometerEventType;
    }

    public void setThermometerEventType(EventTypeThermometer thermometerEventType) {
        this.thermometerEventType = thermometerEventType;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public Double getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }
}