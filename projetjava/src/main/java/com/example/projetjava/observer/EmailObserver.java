package com.example.projetjava.observer;

public class EmailObserver extends EventObserver {
    private String emailAddress;

    public void update(String message) {
        // Logic to send an email notification to the specified email address
        System.out.println("Sending email to " + emailAddress + ": " + message);
    }
}
