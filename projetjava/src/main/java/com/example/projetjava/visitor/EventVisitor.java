
package com.example.projetjava.visitor;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;
@Component 
/* 7.1 Visiteurs proposés
• DeviceStatusVisitor : inspecte les appareils et produit un état synthétique (actif/inactif, configuration,
mesure).
• EventReportVisitor : visite les événements pour calculer le nombre d’événements par type, par appareil et
par période, ainsi que les températures min/max/moyenne ou le volume de détections.*/
public class EventVisitor implements DeviceVisitor{

    private int totevent;
    private float tempmin=100000; private float tempmax=-100000;
    private float tempmoy, sommeTemp;
    private int nbMesures;
    private Map<String, Integer> NbreParType=new HashMap<>(); // sorte de dico 
    // (Type evenement : nbre d'occurence de cet event)
    private Map<String, Integer> NbreParAppareil=new HashMap<>();// par appareil
    private Map<LocalDate, Integer> NbreParPeriode=new HashMap<>(); // meme chose
    
    
    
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
        String typeevent;
    if (deviceEvent.getCameraEventType()!= null){ 
        typeevent=deviceEvent.getCameraEventType().name();
    }
    else if (deviceEvent.getThermometerEventType()!= null){
        typeevent=deviceEvent.getThermometerEventType().name();
    }
    else{ typeevent="inconnu";

    }
    if (NbreParType.containsKey(typeevent)) {
    NbreParType.put(typeevent, NbreParType.get(typeevent) + 1);
    } 
    else {
    NbreParType.put(typeevent, 1); // le principe d'un dico encore
    }
    String typeappareil;
    if (deviceEvent.getDeviceId() != null) {
    typeappareil = "Appareil#" + deviceEvent.getDeviceId();
} else {
    typeappareil = "Inconnu";
}
if (NbreParAppareil.containsKey(typeappareil)){
    NbreParAppareil.put(typeappareil, NbreParAppareil.get(typeappareil)+1);
}
else{
    NbreParAppareil.put(typeappareil, 1);
}
LocalDate periode;
if(deviceEvent.getTimestamp()!=null){
 periode=deviceEvent.getTimestamp().toLocalDate();
 if (NbreParPeriode.containsKey(periode)) {
        NbreParPeriode.put(periode, NbreParPeriode.get(periode) + 1);
    } else {
        NbreParPeriode.put(periode, 1);
    }

}

if (deviceEvent.getValue() != null) {
    float val = deviceEvent.getValue().floatValue();
    nbMesures++;
    sommeTemp += val;
    if (val < tempmin) {
        tempmin = val;
    }
    if (val > tempmax) {
        tempmax = val;
    }
    tempmoy = sommeTemp / nbMesures;
}


}
    @Override
    public void reset() {
      totevent = 0;
        tempmin = 100000;
        tempmax = -100000;
        tempmoy = 0;
        nbMesures = 0;
        sommeTemp = 0;
        NbreParType.clear();
        NbreParAppareil.clear();
        NbreParPeriode.clear();
     
    }
    @Override
    public String getReportContent() {
       String rapport = "RAPPORT DES EVENEMENTS \n"; // le string va etre bad long
    rapport += "Total d'evenements : " + totevent + "\n\n";
    rapport += " Par type\n";
    for (String type : NbreParType.keySet()) {
        rapport += type + " : " + NbreParType.get(type) + "\n";
    }

    rapport += "\nPar appareil\n";
    for (String appareil : NbreParAppareil.keySet()) { // on parcourt le map
        rapport += appareil + " : " + NbreParAppareil.get(appareil) + "\n";
    }

    rapport += "\n Par periode\n";
    for (LocalDate date : NbreParPeriode.keySet()) {
        rapport += date + " : " + NbreParPeriode.get(date) + "\n";
    }

    rapport += "\n Temperatures \n";
    if (nbMesures > 0) {
        rapport += "Min: " + tempmin + " | Max: " + tempmax + " | Moyenne: " + tempmoy + "\n";
    } else {
        rapport += "Aucune mesure enregistree.\n";
    }





    return rapport;
    }
      
    




}
