package com.example.projetjava.observer;

public class AlarmObserver extends EventObserver {
    private String alarmId;

    public void update(String message) {
        // Logic to trigger the alarm with the specified alarm ID
        System.out.println("Triggering alarm " + alarmId + ": " + message);
    }

}
