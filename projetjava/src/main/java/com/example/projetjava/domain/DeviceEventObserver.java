package com.example.projetjava.domain;


//interface observateur, definit methodes que les observateurs doivent implementer
public interface DeviceEventObserver {
    void onEvent(DeviceEvent event);  //avec heritage, les classes EmailObserver, AlarmObserver, les observeurs devront
    // posseder les methode de l'interface (comme dans visitor)
                  
    /// que une methode ici a contrario du visiteur ou on en a 5.
    
    //et EventObserveres lancent la fct onEvent
}
