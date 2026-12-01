package com.example.projetjava.observer;

import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class EmailObserver implements EventObserver {

    private static final Logger log = LoggerFactory.getLogger(EmailObserver.class);
    private final String recipient = "admin@smarthome.local";

    @Override
    public String getName() {
        return "email";
    }

    @Override
    public void onEvent(DeviceEvent event) {
        if (event == null || event.getEventType() == null) {
            return;
        }

        EventType type = event.getEventType();
        if (type == EventType.INTRUSION_DETECTED || type == EventType.TEMPERATURE_ABNORMAL) {
            log.info("[EMAIL ALERT -> {}] Type: {} | DeviceId: {} | Value: {} | Msg: {}",
                    recipient,
                    type,
                    event.getDeviceId(),
                    event.getValue(),
                    event.getMessage());
        }
    }
}
