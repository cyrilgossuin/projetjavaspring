package com.example.projetjava.visitor;
import java.util.*;

import org.springframework.stereotype.Component;

import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;
/*• DeviceStatusVisitor : inspecte les appareils et produit un état synthétique (actif/inactif, configuration,
mesure).*/
@Component 
public class DeviceStatutVisitor implements DeviceVisitor{




    private Map<String, Integer> Nbrestatut=new HashMap<>();
    private Map<String, String> Details=new HashMap<>();
    private int totdevice=0;
    @Override
    public String getName() {
        return "Rapport statut";
      
    }

    @Override
    public void visit(Device device) {
        totdevice++;
        String statut;
        // compteur des status
        if (device.getStatus()!=null){
            statut=device.getStatus().name(); //name prend le nom de enum
        }
        else{
            statut="Statut inconnu";
        }
        if (Nbrestatut.containsKey(statut)){
            Nbrestatut.put(statut, Nbrestatut.get(statut)+1);

        }
        else{
            Nbrestatut.put(statut, 1);
        }
        // details 


        String nom=device.getName();
        String details = "Type : " + device.getDeviceType()
        + " | Statut : " + statut
        + " | Para : " + device.getParameter1()
        + " | Mesure : " + device.getMeasurement1();
        Details.put(nom, details);

    }

    @Override
    public void visit(DeviceEvent deviceEvent) {
       // y'a rien
    }

    @Override
    public void reset() {
        totdevice = 0;
        Nbrestatut.clear();
        Details.clear();
    }

    @Override
    public String getReportContent() {
        String rapport;
        rapport="Rapport de statut de tous les appareils \n";

        rapport += "Total d'appareils : " + totdevice + "\n\n";
        rapport+="Rapport par statut \n";
        for (String statut : Nbrestatut.keySet()){
            rapport+= statut + " : "  +  Nbrestatut.get(statut) + "\n";
        }


        rapport += "Details des appareils \n";
        for (String nom : Details.keySet()){
            rapport+= nom + " : "  +  Details.get(nom) + "\n";
        }

   


         rapport+="Cyril est un vrai goat, Thomas aussi, vive IG \n";
        return rapport;
    }
    
}
