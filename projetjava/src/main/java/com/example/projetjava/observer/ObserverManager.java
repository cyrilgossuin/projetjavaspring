package com.example.projetjava.observer;

import com.example.projetjava.domain.DeviceEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class ObserverManager {

    private static final Logger log = LoggerFactory.getLogger(ObserverManager.class);

    private final Map<String, EventObserver> registry = new LinkedHashMap<>();
    private final Set<String> activeNames = new LinkedHashSet<>();

    public ObserverManager(List<EventObserver> observers) {
        if (observers != null) {
            for (EventObserver observer : observers) {
                if (observer != null && observer.getName() != null) {
                    String key = observer.getName().toLowerCase();
                    registry.put(key, observer);
                    activeNames.add(key); // actif par défaut, modifiable via attach/detach
                }
            }
        }
    }

    public boolean attach(String name) {
        if (name == null) {
            return false;
        }
        String key = name.toLowerCase();
        if (!registry.containsKey(key)) {
            log.warn("Observateur inconnu : {}", name);
            return false;
        }
        boolean added = activeNames.add(key);
        log.info("Observateur '{}' attaché (déjà actif: {})", key, !added);
        return true;
    }

    public boolean detach(String name) {
        if (name == null) {
            return false;
        }
        String key = name.toLowerCase();
        boolean removed = activeNames.remove(key);
        log.info("Observateur '{}' détaché (était actif: {})", key, removed);
        return removed;
    }

    public Set<String> getAvailableObserverNames() {
        return Collections.unmodifiableSet(registry.keySet());
    }

    public Set<String> getActiveObserverNames() {
        return Collections.unmodifiableSet(activeNames);
    }

    public void notifyAll(DeviceEvent event) {
        if (event == null) {
            return;
        }
        for (String name : activeNames) {
            EventObserver observer = registry.get(name);
            if (observer != null) {
                observer.onEvent(event);
            }
        }
    }
}
