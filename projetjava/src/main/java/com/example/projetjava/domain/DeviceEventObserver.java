package com.example.projetjava.domain;


//interface observateur, definit methodes que les observateurs doivent implementer
public interface DeviceEventObserver {
    void onEvent(DeviceEvent event);  //avec heritage, les classes EmailObserver, AlarmObserver
                                     //et EventObserveres lancent la fct onEvent
}
