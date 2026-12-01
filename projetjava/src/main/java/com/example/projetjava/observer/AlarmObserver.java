package com.example.projetjava.observer;

import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class AlarmObserver implements EventObserver {

    private static final Logger log = LoggerFactory.getLogger(AlarmObserver.class);

    @Override
    public String getName() {
        return "alarm";
    }

    @Override
    public void onEvent(DeviceEvent event) {
        if (event == null || event.getEventType() == null) {
            return;
        }

        EventType type = event.getEventType();
        if (type == EventType.INTRUSION_DETECTED || type == EventType.TEMPERATURE_ABNORMAL) {
            log.warn("[ALARM TRIGGERED - BEEP BEEP!] Type: {} | DeviceId: {} | Value: {} | Msg: {}",
                    type,
                    event.getDeviceId(),
                    event.getValue(),
                    event.getMessage());
        }
    }
}
