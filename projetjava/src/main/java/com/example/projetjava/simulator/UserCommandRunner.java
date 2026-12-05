package com.example.projetjava.simulator;
import java.util.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.projetjava.observer.ObserverManager;

@Component 
public class UserCommandRunner implements CommandLineRunner {
    private ObserverManager observerManager;


    public UserCommandRunner(ObserverManager observerManager) {
        this.observerManager = observerManager;
    }

    @Override 
    public void run(String... args) { // methode propre a spring me demandez pas pourquoi
        Scanner scanner = new Scanner(System.in);
        boolean running = true; 
        while(running==true){
            System.out.format("MENU : \n");
            System.out.format("1 - Activer les notifications (Observer)\n");
            System.out.format("2 - Désactiver les notifications (Observer)\n");
            System.out.format("3 - Générer un rapport PDF (Visitor)\n ");
            System.out.format("4 - Quitter le menu \n");
            System.out.format("Quel choix souhaitez vous : \n");

            String choix=scanner.nextLine();

            switch(choix){
                case "1" :
                  sousObserver(true);  
                  break;
                case "2":
                    sousObserver(false);
                    break;
                case "3":
                    // TO DO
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

    public void sousObserver(boolean activer){
        Scanner scanner = new Scanner(System.in);
        System.out.format("Sous menu - choisir (activation) observatreur \n");
        System.out.format("1 - Observer Alarme \n");
        System.out.format("2 - Email \n");
        System.out.format("3 - Comment l appeler \n");
        System.out.format("Votre choix : \n");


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

        //TO DO
    }
}
