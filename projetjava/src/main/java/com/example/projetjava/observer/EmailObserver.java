package com.example.projetjava.observer;
import com.example.projetjava.domain.DeviceEventObserver;
import com.example.projetjava.domain.DeviceEvent;
import org.springframework.stereotype.Component;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;


@Component //dit a spring de gerer cette classe
public class EmailObserver implements DeviceEventObserver {
    public void onEvent(DeviceEvent event) {
        // C'est ICI qu'on regarde event et qu'on lance l'action d'alarme
       if (EventTypeCamera.MOTION_DETECTED == event.getCameraEventType()) {
            System.out.println("Email : mouvement détecté DANS EMAIL OBSERVER");
        }
        if (EventTypeThermometer.TEMPERATURE_CHANGED == event.getThermometerEventType()) {
            System.out.println("Email : température a changé DANS EMAIL OBSERVER");
        }
    }
}
