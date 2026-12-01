package com.example.projetjava.domain;
import java.time.LocalDateTime;

import com.example.projetjava.visitor.DeviceVisitor;
import jakarta.persistence.*;


@Entity  // on fait du sql lol
public class DeviceEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // pr incrementer 
    private long id;

    //private EventType eventType;
    private LocalDateTime timestamp;
    private Long deviceId;
    private Double value;
    private String message;
    public DeviceEvent() {

    }

    public DeviceEvent(EventType eventType, LocalDateTime timestamp, Long deviceId , Double value, String message ){
        this.eventType = eventType;
        this.timestamp = timestamp;
        this.deviceId = deviceId;
        this.value = value;
        this.message = message;

    }
    public void accept(DeviceVisitor visitor) {
    visitor.visit(this);
} //la methode device et deviceevent peuvent etre visitee par visitor et 
// les autres (pattern visiteur)

    public Long getId() { 
        return id; 
    }
    public EventType getEventType() { 
        return eventType;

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
        return message; }
    
}
