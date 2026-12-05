package com.example.projetjava.observer;
import org.springframework.stereotype.Component;
import com.example.projetjava.domain.DeviceEventObserver;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;
import com.example.projetjava.domain.DeviceEvent;


//observateur, definit methodes que les observateurs doivent implementer
@Component //dit a spring de gerer cette classe
public class AlarmObserver implements DeviceEventObserver {
    public void onEvent(DeviceEvent event) {
        // C'est ICI qu'on regarde event et qu'on lance l'action d'alarme
    if (EventTypeCamera.INTRUSION_DETECTED == event.getCameraEventType()) {
            System.out.println("ALARME : intrusion détectée DANS ALARM OBSERVER");
        }
        if (EventTypeThermometer.TEMPERATURE_ABNORMAL == event.getThermometerEventType()) {
            System.out.println("ALARME : temperature anormale détectée DANS ALARM OBSERVER");
        }
    }
}
