package com.example.projetjava.visitor;
import java.io.FileOutputStream;
import java.util.*;

import org.springframework.stereotype.Service;

import com.example.projetjava.repository.DeviceEventRepository;
import com.example.projetjava.repository.DeviceRepository;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;

/// import pr le pdf
/// 
import java.io.File;
import java.io.FileOutputStream;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;


@Service
public class VisitorManager {
        /* 
                
        */
        private List<DeviceVisitor> visiteurs;
        private DeviceEventRepository eventRepository;
        private DeviceRepository deviceRepository;

// repository gere les donnees c typiquement pour eviter =new(Object)
        public VisitorManager( List<DeviceVisitor> visiteurs, 
                DeviceEventRepository eventRepository,
                 DeviceRepository deviceRepository){
                        this.visiteurs=visiteurs;
                        this.eventRepository=eventRepository;
                        this.deviceRepository=deviceRepository;

        }


        // getters

        public List<DeviceVisitor>getVisitors(){
                return visiteurs;
        
        }
        /* Choisir un visiteur : device stats, event report; sélectionner un appareil ou l’ensemble des appareils
devant en bénéficier. */

        public String runEnsemble(DeviceVisitor visitor){ /*  on met l interface en argument, ca veut dire que cette
                 fonction accepte n importe quel objet de l interface : donc ici elle acccepte status et event*/
                visitor.reset();
                List<Device> devices = deviceRepository.findAll(); // SELECT * FROM device sqllll
                for(Device d :devices){
                        d.accept(visitor); // faut que l'appareil accepte le visiteur


                }
                List<DeviceEvent> events = eventRepository.findAll();
                for (DeviceEvent e : events) {
                e.accept(visitor); 
                } // pareil ici



                return visitor.getReportContent(); // on doit donner en retour le rapport


        }
        public String runUnique(DeviceVisitor visitor, long deviceId){
                visitor.reset();
                Device device = deviceRepository.findById(deviceId).orElse(null);
                if(device !=null){
                     device.accept(visitor); // device doit accept le visitor

                }else{
                       return "Appareil introuvable";
                }
        
                List<DeviceEvent> events = eventRepository.findAll(); //findAll renvoie une liste
                for (DeviceEvent e : events) {
                if (e.getDeviceId() != null && e.getDeviceId() == deviceId) {
                 e.accept(visitor); // device event doit acceoter le visitor aussi
    }
}




                return visitor.getReportContent();

        }

        // pas de moi mais on a jamais appris a ecrire dans un pdf donc je pars
        // du principe que.....
        public String exportToPdf(String contenu, String nomFichier) {
        new File("reports").mkdirs();
        String chemin = "reports/" + nomFichier + ".pdf";

        try {
                Document doc = new Document();
                PdfWriter.getInstance(doc, new FileOutputStream(chemin));
                doc.open();
                doc.add(new Paragraph(contenu));
                doc.close();
        } catch (Exception e) {
                e.printStackTrace();
        }

        return chemin;
}

}
