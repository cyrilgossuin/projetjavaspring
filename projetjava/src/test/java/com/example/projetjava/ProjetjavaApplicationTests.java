package com.example.projetjava;

import org.junit.jupiter.api.Test;
import com.example.projetjava.observer.ObserverManager;
import com.example.projetjava.visitor.DeviceStatutVisitor;
import com.example.projetjava.observer.EmailObserver;
import com.example.projetjava.observer.AlarmObserver;
import com.example.projetjava.observer.EventObserver;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

class ProjetjavaApplicationTests {

	// on fait les tests pour le pattern observer, on test les enable et disable
	// observer, on test aussi les event null et event ok pour chaque observer
	private ObserverManager createManager() {
		return new ObserverManager(Map.of(
				"emailObserver", new EmailObserver(),
				"alarmObserver", new AlarmObserver(),
				"eventObserver", new EventObserver()));
	}

	@Test
	void ObserverManagerTest() {

		ObserverManager observerManager = createManager();
		// on test avec un truc qui existe --> emailObserver
		assertDoesNotThrow(() -> observerManager.enableObserver("emailObserver"));
		assertDoesNotThrow(() -> observerManager.disableObserver("emailObserver"));
		// on test avec un truc qui existe pas et ok si erreur
		assertThrows(IllegalArgumentException.class, () -> {
			observerManager.enableObserver("biteobserver");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			observerManager.disableObserver("biteobserver");
		});

	}

	@Test
	// on test avec un manager vide et on test enable observer et ok si erreur
	void ObserverManagervideTest() {
		ObserverManager managervide = new ObserverManager(Map.of());

		assertThrows(IllegalArgumentException.class, () -> managervide.enableObserver("emailObserver"));
	}

	@Test
	void emailObservernullEventTest() {
		EmailObserver emailObserver = new EmailObserver();
		// on test avec un event null et le test est reussi si erreur lancé
		assertThrows(NullPointerException.class, () -> {
			emailObserver.onEvent(null);
		});
	}

	@Test
	void emailObserverokEventTest() {
		EmailObserver emailObserver = new EmailObserver();
		// on crée un event de type camera avec une détection de mouvement et on test
		DeviceEvent event = new DeviceEvent(
				EventTypeCamera.MOTION_DETECTED,
				LocalDateTime.now(),
				1L,
				null,
				"Mouvement détecté");
		assertDoesNotThrow(() -> emailObserver.onEvent(event));

		// on crée un event de type thermometer avec un changement de température et on
		// test
		DeviceEvent event2 = new DeviceEvent(
				EventTypeThermometer.TEMPERATURE_CHANGED,
				LocalDateTime.now(),
				1L,
				null,
				"Changement de température");
		assertDoesNotThrow(() -> emailObserver.onEvent(event2));
	}

	@Test
	void alarmObservernullEventTest() {
		AlarmObserver alarmObserver = new AlarmObserver();
		// on test avec un event null et le test est reussi si erreur lancé
		assertThrows(NullPointerException.class, () -> {
			alarmObserver.onEvent(null);
		});

	}

	@Test
	void alarmObserverokEventTest() {
		AlarmObserver alarmObserver = new AlarmObserver();
		// on crée un event de type camera avec une détection de mouvement et on test
		DeviceEvent event = new DeviceEvent(
				EventTypeCamera.INTRUSION_DETECTED,
				LocalDateTime.now(),
				1L,
				null,
				"Intrusion détectée");
		assertDoesNotThrow(() -> alarmObserver.onEvent(event));

		// on crée un event de type thermometer avec un changement de température et on
		// test
		DeviceEvent event2 = new DeviceEvent(
				EventTypeThermometer.TEMPERATURE_ABNORMAL,
				LocalDateTime.now(),
				1L,
				null,
				"Température anormale");
		assertDoesNotThrow(() -> alarmObserver.onEvent(event2));
	}

	@Test
	void eventObservernullEventTest() {
		EventObserver eventObserver = new EventObserver();
		// on test avec un event null et le test est reussi si erreur lancée
		assertThrows(NullPointerException.class, () -> {
			eventObserver.onEvent(null);
		});
	}

	@Test
	// pareil que alarm et email observer mais pour event observer
	void eventObserverokEventTest() {
		EventObserver eventObserver = new EventObserver();
		DeviceEvent event = new DeviceEvent(
				EventTypeCamera.INTRUSION_DETECTED,
				LocalDateTime.now(),
				1L,
				null,
				"Événement caméra");

		assertDoesNotThrow(() -> eventObserver.onEvent(event));
		DeviceEvent event2 = new DeviceEvent(
				EventTypeThermometer.TEMPERATURE_ABNORMAL,
				LocalDateTime.now(),
				1L,
				null,
				"Événement thermomètre");
		assertDoesNotThrow(() -> eventObserver.onEvent(event2));
	}

	// on test maintenant le pattern visitor

	@Test
	void deviceStatutVisitorTest() {
		// On vérifie le nom du visiteur et le contenu
		DeviceStatutVisitor visitor = new DeviceStatutVisitor();

		assertEquals("Rapport statut", visitor.getName());
		assertNotNull(visitor.getReportContent());
		assertTrue(visitor.getReportContent().contains("Total d'appareils : 0"));
	}

	@Test
	void deviceStatutVisitorVisitDeviceTest() {
		//on crée un device qui on l'ajoute au rapport et on vérifie
		DeviceStatutVisitor visitor = new DeviceStatutVisitor();
		Device device = new Device("Capteur salon", null, null, 0f, LocalDate.now());

		assertDoesNotThrow(() -> visitor.visit(device));

		String rapport = visitor.getReportContent();
		assertNotNull(rapport);
		assertTrue(rapport.contains("Total d'appareils : 1"));
		assertTrue(rapport.contains("Capteur salon"));
	}

	@Test
	void deviceStatutVisitorResetTest() {
		//on fait pareil mais avec un rest pour verif
		DeviceStatutVisitor visitor = new DeviceStatutVisitor();
		Device device = new Device("Caméra entrée", null, null, 0f, LocalDate.now());

		visitor.visit(device);
		assertTrue(visitor.getReportContent().contains("Total d'appareils : 1"));

		assertDoesNotThrow(visitor::reset);
		assertTrue(visitor.getReportContent().contains("Total d'appareils : 0"));
	}

}