package com.example.projetjava.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventTypeThermometer;
import com.example.projetjava.observer.ObserverManager;
import com.example.projetjava.repository.DeviceEventRepository;
import com.example.projetjava.repository.DeviceRepository;
import java.time.LocalDateTime;
import com.example.projetjava.domain.EventTypeCamera;

import com.example.projetjava.http.DeviceMessage;


@Service
public class DeviceEventService {
    private final DeviceRepository devices;
    private final DeviceEventRepository events;
    private final ObserverManager observerManager;

    public DeviceEventService(DeviceRepository devices,
                              DeviceEventRepository events,
                              ObserverManager observerManager) {
        this.devices = devices;
        this.events = events;
        this.observerManager = observerManager;
    }

    @Transactional
    public void process(DeviceMessage msg) {
        Device device = devices.findById(msg.deviceId())
            .orElseThrow(() -> new IllegalArgumentException(
                "Appareil inconnu"));
        DeviceEvent event = null;
        int moyenne = 18;
        // Création Event
        if(msg.type().equals("thermometer")) {
            if(msg.value() < 10 || msg.value() > 25) {
                event = new DeviceEvent(EventTypeThermometer.TEMPERATURE_ABNORMAL, LocalDateTime.now(), msg.deviceId(), msg.value(), "Température anormale");
            }
            else if(msg.value() < moyenne - 2 || msg.value() > moyenne + 2) {
                event = new DeviceEvent(EventTypeThermometer.TEMPERATURE_CHANGED, LocalDateTime.now(), msg.deviceId(), msg.value(), "Température changée");
            }
        } 
        else if(msg.type().equals("camera")) {
            if(msg.value() == 1) {
                event = new DeviceEvent(EventTypeCamera.MOTION_DETECTED, LocalDateTime.now(), msg.deviceId(), msg.value(), "Mouvement détecté");
            }
            else if(msg.value() == 2) {
                event = new DeviceEvent(EventTypeCamera.INTRUSION_DETECTED, LocalDateTime.now(), msg.deviceId(), msg.value(), "Intrusion détectée");
            }
        }
        else {
            throw new IllegalArgumentException("Type d'appareil inconnu");
        }
        // 1. Vérifier que l'appareil est actif.
        // 2. Comparer la mesure aux valeurs précédentes/seuils.
        // 3. Mettre à jour la mesure courante.
        // 4. Construire et enregistrer le DeviceEvent.
        
        if(event == null) {
            throw new IllegalArgumentException("Aucun événement à traiter");
        }
        else{
        event.setMessage(event.getMessage() + " : " + device.getName());
        events.save(event);

        // Notifier après validation et création de l'événement.

        observerManager.notifyObservers(event);}
    }
}
