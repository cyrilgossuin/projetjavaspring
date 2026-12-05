package com.example.projetjava.observer;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.DeviceEventObserver;


//diffuseur, garde la liste des observer et permet de les activer ou desactiver
@Component //pour que Spring puisse l'injecter dans d'autres classes
public class ObserverManager implements DeviceEventObserver {
    // Map of available observers
    private final Map<String, DeviceEventObserver> availableObservers; //map avec toutes les instance/beans qui heritent de
                                                                    //  DeviceEventObserver, donc EmailObserver, 
                                                                    // AlarmObserver et EventObserver
                                                                    //La map est crée elle meme (grace à Spring)
    // Uniquement les observateurs actuellement actifs
    private final List<DeviceEventObserver> activeObservers = new ArrayList<>();


    public ObserverManager(Map<String, DeviceEventObserver> availableObservers) {
        this.availableObservers = availableObservers; //constructeur qui fait une liste de toutes les classes
                                                    //  qui heritent de DeviceEventObserver, donc EmailObserver, 
                                                    // AlarmObserver et EventObserver
    }

    // si on veut activer un observateur, on le fait avec son nom
    public void enableObserver(String name) {
        DeviceEventObserver observer = availableObservers.get(name);
        if (observer == null) {
            throw new IllegalArgumentException("Unknown observer: " + name);
        }
        if (!activeObservers.contains(observer)) {
            activeObservers.add(observer);
        }
    }

    //si on veut enlever un observateur de la liste des observateurs actifs, on le fait avec son nom
    public void disableObserver(String name) {
        DeviceEventObserver observer = availableObservers.get(name);
        if (observer == null) {
            throw new IllegalArgumentException("Unknown observer: " + name);
        }
        activeObservers.remove(observer);
    }

    // dit aux observer actif que event a eu lieu, et dit d'agir
    public void notifyObservers(DeviceEvent event ) {  //fct attend la type d'event, pour lancer la reaction que event demande
        for (DeviceEventObserver observer : activeObservers) {
            observer.onEvent(event);   //lance reaction, ici envoie alarme ou mail en fct de event
        }
    }



    /*
    Faire un truc genre : 
        public StockManager(Stock stock,Map<String, Observer> observers) {
        this.stock = stock;
        this.observers = observers;
    }

    public void enableObserver(String name) {
        Observer observer = observers.get(name);
        if (observer == null) {
            throw new IllegalArgumentException(
                    "Unknown observer: " + name);
        }
        stock.addObserver(observer);
    }

    public void disableObserver(String name) {
        Observer observer = observers.get(name);
        if (observer == null) {
            throw new IllegalArgumentException(
                    "Unknown observer: " + name);
        }
        stock.removeObserver(observer);
    }

    */
}
