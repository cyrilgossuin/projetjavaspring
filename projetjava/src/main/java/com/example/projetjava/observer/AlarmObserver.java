package com.example.projetjava.observer;
import javax.sound.sampled.LineUnavailableException;

import org.springframework.stereotype.Component;
import com.example.projetjava.domain.DeviceEventObserver;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;
import com.example.projetjava.domain.DeviceEvent;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;


//observateur, definit methodes que les observateurs doivent implementer
@Component //dit a spring de gerer cette classe
public class AlarmObserver implements DeviceEventObserver {
    private static final float SAMPLE_RATE = 44100f;

    private void bipBip() {
        new Thread(() -> {
            try {
                playTone(950, 1400);
                Thread.sleep(90);
                playTone(950, 140);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (LineUnavailableException e) {
                // Pas de sortie audio disponible
            }
        }).start();
    }

    private void playTone(int hz, int durationMs) throws LineUnavailableException {
        AudioFormat format = new AudioFormat(SAMPLE_RATE, 16, 1, true, false);
        int numSamples =  44100;//(int) ((durationMs / 1000.0) * SAMPLE_RATE);
        byte[] buffer = new byte[numSamples];

        for (int i = 0; i < numSamples; i++) {
            double angle = 2.0 * Math.PI * i * hz / SAMPLE_RATE;
            buffer[i] = (byte) (Math.sin(angle) * 80);
        }

        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
            System.out.println("Playing tone: ");
            line.open(format);
            line.start();
            line.write(buffer, 0, buffer.length);
            line.drain();
            line.stop();
            line.close();
        }
    }
    public void onEvent(DeviceEvent event) {
        // C'est ICI qu'on regarde event et qu'on lance l'action d'alarme
    if (EventTypeCamera.INTRUSION_DETECTED == event.getCameraEventType()) {
            bipBip();
            System  .out.println("BIP BIP");
        }
        if (EventTypeThermometer.TEMPERATURE_ABNORMAL == event.getThermometerEventType()) {
            bipBip();
            System  .out.println("BIP BIP" );
        }
    }
}
