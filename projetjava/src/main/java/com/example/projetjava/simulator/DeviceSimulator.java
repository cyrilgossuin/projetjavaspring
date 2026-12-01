package com.example.projetjava.simulator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.projetjava.service.DeviceEventService;
import com.example.projetjava.domain.CameraDevice;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.DeviceStatus;
import com.example.projetjava.domain.DeviceType;
import com.example.projetjava.domain.ThermometerDevice;
import com.example.projetjava.domain.DeviceMessage;
import java.time.LocalDateTime;
@Component
public class DeviceSimulator implements CommandLineRunner {
    private final DeviceEventService eventService;
    public DeviceSimulator(DeviceEventService eventService) {
    this.eventService = eventService;
    }
    @Override
    public void run(String... args) {
    // Envoyer plusieurs DeviceMessage fictifs :
    // mouvement, intrusion, température normale,
    // variation importante, température anormale.
    // Chaque message passe par eventService.process(...).
    Device camera = new CameraDevice("Caméra Entrée", DeviceType.CAMERA, DeviceStatus.ACTIVE, LocalDateTime.now(), 0.0f, 0.0f);
    camera = deviceRepository.save(camera);

    DeviceEvent event = new DeviceEvent(EventType.MOTION_DETECTED, LocalDateTime.now(), camera.getId(), 0.0, "Mouvement détecté");
    eventService.process(event);
    DeviceEvent event1 = new DeviceEvent(EventType.INTRUSION_DETECTED, LocalDateTime.now(), camera.getId(), 0.0, "Intrusion détectée");
    eventService.process(event1);

    Device thermometre = new ThermometerDevice("Thermomètre dehors", DeviceType.THERMOMETER, DeviceStatus.ACTIVE, LocalDateTime.now(), 0.0f, 0.0f);
    thermometre = deviceRepository.save(thermometre);

    DeviceEvent event2 = new DeviceEvent(EventType.TEMPERATURE_CHANGED, LocalDateTime.now(), thermometre.getId(), 25.0, "Température normale");
    eventService.process(event2);
    DeviceEvent event3 = new DeviceEvent(EventType.TEMPERATURE_CHANGED, LocalDateTime.now(), thermometre.getId(), 35.0, "Variation importante");
    eventService.process(event3);
    DeviceEvent event4 = new DeviceEvent(EventType.TEMPERATURE_CHANGED, LocalDateTime.now(), thermometre.getId(), 10.0, "Température anormale");
    eventService.process(event4);

 }
}