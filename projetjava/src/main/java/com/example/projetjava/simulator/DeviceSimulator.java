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
    Device camera = new Device();
    camera.setName("Caméra Entrée");
    camera.setDeviceType(DeviceType.CAMERA);
    camera.setStatus(DeviceStatus.ACTIVE);
    camera.setInstallationDate(java.time.LocalDateTime.now());
    camera.setparameter1(0.0f);
    camera.setMeasurement1(0.0f);
    camera = deviceRepository.save(camera);

    DeviceMessage message = new DeviceMessage();
    message.setDevice(camera);
    message.setMessage("Mouvement détecté");
    eventService.process(message);

    Device thermometre = new Device();
    thermometre.setName("Thermomètre dehors");
    thermometre.setDeviceType(DeviceType.THERMOMETER);
    thermometre.setStatus(DeviceStatus.ACTIVE);
    thermometre.setInstallationDate(java.time.LocalDateTime.now());
    thermometre.setparameter1(0.0f);
    thermometre.setMeasurement1(0.0f);
    thermometre = deviceRepository.save(thermometre);

    DeviceMessage message2 = new DeviceMessage();
    message2.setDevice(thermometre);    
    message2.setMessage("Température anormale détectée");
    eventService.process(message2);

 }
}