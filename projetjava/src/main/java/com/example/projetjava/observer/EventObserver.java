package com.example.projetjava.observer;

import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.DeviceEventObserver;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.format.DateTimeFormatter;

@Component
public class EventObserver implements DeviceEventObserver {
    private static final Path FICHIER = Path.of("projetjava", "allevents.txt");
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @Override
    public void onEvent(DeviceEvent event) {
        if (EventTypeCamera.INTRUSION_DETECTED == event.getCameraEventType()) {
            ecrire(event, "ALARME : " + event.getMessage());
        }
        if (EventTypeThermometer.TEMPERATURE_ABNORMAL == event.getThermometerEventType()) {
            ecrire(event, "ALARME : " + event.getMessage());
        }
    }

    private void ecrire(DeviceEvent event, String message) {
        String ligne = event.getTimestamp().format(FORMAT) + " - " + message;
        try {
            Files.writeString(
                    FICHIER,
                    ligne + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.err.println("Impossible d'écrire dans le fichier : " + e.getMessage());
        }
    }
}