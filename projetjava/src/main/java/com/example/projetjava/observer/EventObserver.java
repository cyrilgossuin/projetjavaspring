package com.example.projetjava.observer;

import org.springframework.stereotype.Component;

import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.DeviceEventObserver;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;

//observateur concret, recoit event et declence une action (ex: envoyer un email)
@Component 
public class EventObserver implements DeviceEventObserver{
    public void onEvent(DeviceEvent event){
        // C'est ICI qu'on regarde event et qu'on lance l'action d'alarme
        if (EventTypeCamera.INTRUSION_DETECTED == event.getCameraEventType()) {
            System.out.println("ALARME : intrusion détectée dans EVENT OBSERVER");
        }
        if (EventTypeThermometer.TEMPERATURE_ABNORMAL == event.getThermometerEventType()) {
            System.out.println("ALARME : temperature anormale détectée dans EVENT OBSERVER");
        }
    };
}
