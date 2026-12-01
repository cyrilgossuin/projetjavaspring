
package com.example.projetjava.visitor;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventTypeCamera;
import org.springframework.stereotype.Component;
import java.util.*;
@Component 
/* 7.1 Visiteurs proposés
• DeviceStatusVisitor : inspecte les appareils et produit un état synthétique (actif/inactif, configuration,
mesure).
• EventReportVisitor : visite les événements pour calculer le nombre d’événements par type, par appareil et
par période, ainsi que les températures min/max/moyenne ou le volume de détections.*/
public class EventVisitor implements DeviceVisitor{

    private int totevent;
    private float tempmin, tempmax, tempmoy;
    private Map<EventTypeCamera, Integer> NbreParType=new HashMap<>(); // sorte de dico 
    // (Type evenement : nbre d'occurence de cet event)
    private Map<String, Integer> NbreParAppareil=new HashMap<>();// par appareil
    private Map<String, Integer> NbreParPeriode=new HashMap<>(); // meme chose
    
    
    
    
    @Override
    public String getName() {
        return "Rapport event";
    }
    @Override
    public void visit(Device device) {
        // ici on s'en fout des appareils car c le visiteur de Event !!!!
    }
    @Override
    public void visit(DeviceEvent deviceEvent) {
       // Event Manager va boucler sur tous les evenement 
       // -> on incremente totevent
       totevent++;


       EventTypeCamera type=deviceEvent.getEventType(); // on trouve le type
       // A FINIR
         }
    @Override
    public void reset() {
      
     
    }
    @Override
    public String getReportContent() {
        return "t";
    }
      
    




}
