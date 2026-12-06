package com.example.projetjava.simulator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import com.example.projetjava.service.DeviceEventService;
import com.example.projetjava.domain.CameraDevice;
import com.example.projetjava.domain.DeviceStatus;
import com.example.projetjava.domain.DeviceType;
import com.example.projetjava.domain.ThermometerDevice;
import com.example.projetjava.repository.DeviceRepository;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;
import java.time.LocalDate;


//juste un simulator pour envoyer des events fictifs, pas de logique de simulation complexe
@Component
@Order(1)

public class DeviceSimulator implements CommandLineRunner {
    private DeviceEventService eventService; // jsp qui a fait ca mais c'est la seule erreur qu'il nous reste?
    private DeviceRepository repository_camera;
    private DeviceRepository repository_thermo;

    public DeviceSimulator(DeviceEventService eventService, DeviceRepository repository_thermo,
    DeviceRepository repository_camera) {
        this.eventService = eventService;
        this.repository_camera = repository_camera;
        this.repository_thermo = repository_thermo;
    }
    @Override
    public void run(String... args) {
    // Envoyer plusieurs DeviceMessage fictifs :
    // mouvement, intrusion, température normale,
    // variation importante, température anormale.
    // Chaque message passe par eventService.process(...).


    // Création de quelques devices fictifs
    CameraDevice camEntree = new CameraDevice("Caméra Entrée", DeviceType.CAMERA, DeviceStatus.ACTIVE, 75.0f, 12.0f, LocalDate.of(2026, 2, 10), EventTypeCamera.NORMAL);
    CameraDevice camJardin = new CameraDevice("Caméra Jardin", DeviceType.CAMERA, DeviceStatus.ACTIVE, 80.0f, 92.5f, LocalDate.of(2026, 3, 15), EventTypeCamera.MOTION_DETECTED);
    CameraDevice camGarage = new CameraDevice("Caméra Garage", DeviceType.CAMERA, DeviceStatus.MAINTENANCE, 50.0f, 0.0f, LocalDate.of(2026, 1, 20), EventTypeCamera.NORMAL);
    // Sauvegarde des devices dans le repository
    repository_camera.save(camEntree);
    repository_camera.save(camJardin);
    repository_camera.save(camGarage);

    

    // Création de quelques thermomètres fictifs
    ThermometerDevice thermoSalon = new ThermometerDevice("Thermomètre Salon", DeviceType.THERMOMETER, DeviceStatus.ACTIVE, 26.0f, 21.5f, LocalDate.of(2026, 2, 1), EventTypeThermometer.NORMAL);
    ThermometerDevice thermoChambre = new ThermometerDevice("Thermomètre Chambre", DeviceType.THERMOMETER, DeviceStatus.ACTIVE, 24.0f, 29.0f, LocalDate.of(2026, 4, 5), EventTypeThermometer.NORMAL);
    ThermometerDevice thermoCave = new ThermometerDevice("Thermomètre Cave", DeviceType.THERMOMETER, DeviceStatus.INACTIVE, 15.0f, 12.0f, LocalDate.of(2025, 11, 12), EventTypeThermometer.TEMPERATURE_ABNORMAL);
    //
    repository_thermo.save(thermoSalon);
    repository_thermo.save(thermoChambre);
    repository_thermo.save(thermoCave);
 }
}