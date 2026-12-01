package com.example.projetjava.visitor;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;

public interface DeviceVisitor { // interface donc les visiteurs doivent implementer
// les methodes presentes dans l'interface
    
    String getName(); // le visitor doit fournir son nom
    void visit(Device device); // lorsque le visit explore device
    // action a executer
    void visit (DeviceEvent deviceEvent); // lorsque le visiteur inspecte un 
    // event
    void reset();



    // il faut maintenant recup le rapport du visiteur il faut 
    // prendre le rapport

    String getReportContent();
    
}
