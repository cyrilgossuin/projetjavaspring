package com.example.projetjava;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.http.DeviceMessage;
import com.example.projetjava.observer.ObserverManager;
import com.example.projetjava.repository.DeviceRepository;
import com.example.projetjava.service.DeviceEventService;
import com.example.projetjava.visitor.DeviceStatutVisitor;
import com.example.projetjava.visitor.VisitorManager;

// pr le pdf
import java.io.File;

@SpringBootTest
class ProjetjavaApplicationTests {
	@Autowired
	private VisitorManager visitorManager;
	@Test
	void contextLoads() {
	}
	/* PAS DE MOI Juste pr tester jacouille la fripouille */
	@Test
	void testVisitor() {
		DeviceStatutVisitor visitor = new DeviceStatutVisitor();
		String rapport = visitorManager.runEnsemble(visitor);
		String cheminPdf = visitorManager.exportToPdf(rapport, "rapport_test");
		assertTrue(new File(cheminPdf).exists());

		System.out.println("=== RAPPORT VISITEUR ===");
		System.out.println(rapport);

		assertNotNull(rapport);




	}
	
@Autowired
private ObserverManager observerManager;

@Test
void testObserverPattern() {
    // 1. Activer les observateurs (attention : noms des beans Spring en minuscule au début)
    observerManager.enableObserver("alarmObserver");
    observerManager.enableObserver("emailObserver");

    // 2. Créer un événement d'intrusion caméra
    DeviceEvent eventIntrusion = new DeviceEvent();
    eventIntrusion.setCameraEventType(EventTypeCamera.INTRUSION_DETECTED);

    // 3. Notifier les observateurs actifs -> doit afficher l'alarme en console
    observerManager.notifyObservers(eventIntrusion);

    // 4. Désactiver alarmObserver et tester un mouvement
    observerManager.disableObserver("alarmObserver");
    DeviceEvent eventMouvement = new DeviceEvent();
    eventMouvement.setCameraEventType(EventTypeCamera.MOTION_DETECTED);

    // -> Seul emailObserver doit réagir
    observerManager.notifyObservers(eventMouvement);
}

}

