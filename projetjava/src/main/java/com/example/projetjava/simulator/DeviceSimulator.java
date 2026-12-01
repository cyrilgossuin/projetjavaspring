package com.example.projetjava.simulator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.projetjava.service.DeviceEventService;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceStatus;
import com.example.projetjava.domain.DeviceType;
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

    Device thermometre = new ThermometerDevice("Thermomètre dehors", DeviceType.THERMOMETER, DeviceStatus.ACTIVE, LocalDateTime.now(), 0.0f, 0.0f);
    thermometre = deviceRepository.save(thermometre);

 }
}