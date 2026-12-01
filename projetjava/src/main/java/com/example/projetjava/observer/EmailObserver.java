package com.example.projetjava.observer;
import com.example.projetjava.domain.DeviceEventObserver;
import com.example.projetjava.domain.DeviceEvent;
import org.springframework.stereotype.Component;
import com.example.projetjava.domain.EventTypeThermometer;

@Component("email")
public class EmailObserver implements DeviceEventObserver {

    private String emailAddress = "admin@example.com";

    public EmailObserver() {
    }

    public EmailObserver(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void onEvent(DeviceEvent event) {
        if (event.getThermometerEventType() == EventTypeThermometer.TEMPERATURE_ABNORMAL) {
            System.out.println("Sending email to " + emailAddress + ": Température anormale sur " + event);
        }
    }
}
