package com.example.projetjava.simulator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import com.example.projetjava.service.DeviceEventService;
import com.example.projetjava.domain.CameraDevice;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceStatus;
import com.example.projetjava.domain.DeviceType;
import com.example.projetjava.domain.ThermometerDevice;
import com.example.projetjava.http.DeviceMessage;
import com.example.projetjava.repository.DeviceRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

import com.example.projetjava.observer.*;

//juste un simulator pour envoyer des events fictifs, pas de logique de simulation complexe
@Component
@Order(1)

public class DeviceSimulator implements CommandLineRunner {
    private DeviceEventService eventService;

    private DeviceRepository deviceRepository; // on va l'utiliser pr creer des objets (camera etc)
    public DeviceSimulator(DeviceRepository deviceRepository, DeviceEventService eventService) {
        this.deviceRepository = deviceRepository;
        this.eventService = eventService;
       
    }

    
@Override 
public void run(String ... args){
    if (deviceRepository.count()==0){ // si on ne contient pas encore d'appareils
    deviceRepository.save(new CameraDevice("Camera 1", DeviceType.CAMERA, DeviceStatus.ACTIVE, 75.0f, LocalDate.now() ));
    deviceRepository.save(new CameraDevice("Camera 2", DeviceType.CAMERA, DeviceStatus.ACTIVE, 50.0f, LocalDate.now() ));
    deviceRepository.save(new ThermometerDevice("Thermo Dynamique", DeviceType.THERMOMETER, DeviceStatus.ACTIVE, 55.0f, LocalDate.now() ));

    }







    /*DeviceMessage msg1=new DeviceMessage(1L, 1, LocalDateTime.now(), "camera"); //  Camera : 1 = intrusion ; deviceID value et timestamp, type cam ou thermo
    DeviceMessage msg2=new DeviceMessage(2L, 1, LocalDateTime.now(), "camera");
    DeviceMessage msg3=new DeviceMessage(3L, 23, LocalDateTime.now(), "thermometer");
    DeviceMessage msg4=new DeviceMessage(3L, 65, LocalDateTime.now(), "thermometer");
    DeviceMessage msg5=new DeviceMessage(3L, 75, LocalDateTime.now(), "thermometer");*/

    /*observerManager.enableObserver("alarmObserver");
    observerManager.enableObserver("EmailObserver");*/

    /*eventService.process(msg1);
    eventService.process(msg2);
    eventService.process(msg3);
    eventService.process(msg4);
    eventService.process(msg5);*/
new Thread(() -> {
    Random random = new Random();
    while (true) {
        try {
            //  Caméra 
            int valCam = random.nextInt(3);
           // if(valCam == 1){System.out.println("Evenement 1 cree : Mouvement");}
           // else if(valCam == 2){System.out.println("Evenement 2 cree : Intrusion");}
           // else{System.out.println("Caméra : Rien à signaler");};
            eventService.process(new DeviceMessage(1L +random.nextInt(2), valCam, LocalDateTime.now(), "camera"));            

            // Thermomètre 
            float temp = 8 + random.nextInt(21);
            //System.out.println("Température : " + temp);
            eventService.process(new DeviceMessage(3L, temp, LocalDateTime.now(), "thermometer"));
            //System.out
            // .println();

            Thread.sleep(5000); // Pause de 5 secondes
        } catch (InterruptedException e) {
            break;
        }
        catch (IllegalArgumentException e) {
           
        }
    }
}).start();
}

       
}