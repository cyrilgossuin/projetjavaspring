package com.example.projetjava.simulator;
import java.util.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/// attention de bien les import sinon c'est cassé
import com.example.projetjava.observer.ObserverManager;
import com.example.projetjava.visitor.DeviceStatutVisitor;
import com.example.projetjava.visitor.DeviceVisitor;
import com.example.projetjava.visitor.EventVisitor;
import com.example.projetjava.visitor.VisitorManager;
import org.springframework.core.annotation.Order;

@Component
@Order(2)

public class UserCommandRunner implements CommandLineRunner {
    private ObserverManager observerManager;
    private  VisitorManager visitorManager;
    private  DeviceStatutVisitor deviceStatutVisitor;
    private  EventVisitor eventVisitor;

    public Scanner scanner = new Scanner(System.in);


    public UserCommandRunner(ObserverManager observerManager, VisitorManager visitorManager,
            DeviceStatutVisitor deviceStatutVisitor,
            EventVisitor eventVisitor) {
        this.observerManager = observerManager;
        this.visitorManager=visitorManager;
        this.eventVisitor=eventVisitor;
        this.deviceStatutVisitor=deviceStatutVisitor;
    }

    @Override 
    public void run(String... args) { // methode propre a spring me demandez pas pourquoi
        boolean running = true; 
        while(running==true){
            System.out.format(" \nMENU : \n");
            System.out.format("1 - Activer les notifications (Observer)\n");
            System.out.format("2 - Désactiver les notifications (Observer)\n");
            System.out.format("3 - Générer un rapport PDF (Visitor)\n");
            System.out.format("4 - Quitter le menu \n");
            System.out.format("Cliquez simplement sur enter si jamais le menu a disparu.\n");
            System.out.format("Quel choix souhaitez vous : ");

            String choix=scanner.nextLine();

            switch(choix){
                case "1" :
                    sousObserver(true,"activation");  
                    break;
                case "2":
                    sousObserver(false,"désactivation");
                    break;
                case "3":
                    sousVisitor();
                    break;
                case "4" :
                    running = false;
                    System.out.format("Le menu se ferme");
                    break;
                default:
                    System.out.format("Le choix est invalide");
                    break;
            }


        }
    
    
    
    
    }

    public void sousObserver(boolean activer, String s){
        System.out.format(" \nSous menu - choisir ("+s+") observatreur \n");
        System.out.format("1 - Observer Alarme \n");
        System.out.format("2 - Email \n");
        System.out.format("3 - Alerte fichier \"allevents.txt\" \n");
        System.out.format("Votre choix : ");


        String choix=scanner.nextLine();


        String observerNom=null;

        switch (choix){
            case "1" :
                observerNom="alarmObserver";
                break;
            case "2" :
                observerNom="emailObserver";
                break;
            case "3" :
                observerNom="eventObserver";
                break;
            default:
                System.out.format("Choix invalide");
                return ;


        }



        
        
        
        
        
        if (activer) {
            observerManager.enableObserver(observerNom);
            System.out.println("Activé : " + observerNom);
        } else {
            observerManager.disableObserver(observerNom);
            System.out.println("Désactivé : " + observerNom);
        }
    }


    public void sousVisitor(){

        System.out.format(" \n Sous menu - choisir (visitor) \n");
        System.out.format("1 - Etat des appareils (status) \n ");
        System.out.format("2 - Etat des events (event) \n");
        System.out.format("Votre choix : ");

        String choix=scanner.nextLine();
        DeviceVisitor visiteur=null;
        switch(choix){
            case "1" :
                visiteur=deviceStatutVisitor;
                break;
            case "2":
                visiteur=eventVisitor;
                break;
            default:
                System.out.println("Choix invalide, c'est dommage.");
                return;
        }

        System.out.format("1 - Tous les appareils \n");
        System.out.format("2 - Un appareil précis (par ID) \n");
        System.out.format("Ton choix : ");
        String portee = scanner.nextLine(); 
        String contenu;

        switch (portee){
            case "1":
                contenu=visitorManager.runEnsemble(visiteur);
                break;
            case "2":
                System.out.format("ID de l'appareil : ");
                try {
                    long id = Long.parseLong(scanner.nextLine()); // car scanner prend un string
                    contenu = visitorManager.runUnique(visiteur, id);
                } catch (Exception e) {
                    System.out.format("Id pas valide");
                    return;
                }
                break;
            default:
                System.out.format("Choix invalide.");
                return;
        }
        System.out.format("Veuillez inserer votre nom ? votrenom.pdf (pas besoin du .pdf) \n");
        System.out.format("Votre choix : ");
        String nomFile=scanner.nextLine();

        String chemin=visitorManager.exportToPdf(contenu, nomFile);
        System.out.println("Votre fichier a bien été cree" + chemin);



    }
}
