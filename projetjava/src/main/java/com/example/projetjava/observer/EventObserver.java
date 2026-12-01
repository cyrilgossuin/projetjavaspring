package com.example.projetjava.observer;

import org.springframework.stereotype.Component;

import com.example.projetjava.domain.DeviceEvent;

//observateur concret, recoit event et declence une action (ex: envoyer un email)
@Component 
public class EventObserver {
    public void onEvent(DeviceEvent event){
        // C'est ICI qu'on regarde event et qu'on lance l'action d'alarme
        if ("INTRUSION_DETECTED".equals(event.getCameraEventType())) {
            System.out.println("ALARME : intrusion détectée dans EVENT OBSERVER");
        }
        if ("TEMPERATURE_ABNORMAL".equals(event.getThermometerEventType())) {
            System.out.println("ALARME : temperature anormale détectée dans EVENT OBSERVER");
        }
    };
}
