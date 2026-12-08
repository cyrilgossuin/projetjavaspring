package com.example.projetjava;

import org.junit.jupiter.api.Test;
import com.example.projetjava.observer.ObserverManager;
import com.example.projetjava.observer.EmailObserver;
import com.example.projetjava.observer.AlarmObserver;
import com.example.projetjava.observer.EventObserver;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventTypeCamera;
import com.example.projetjava.domain.EventTypeThermometer;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.Map;

class ProjetjavaApplicationTests {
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
	void ObserverManagervideTest() {
		ObserverManager managervide = new ObserverManager(Map.of());

		assertThrows(IllegalArgumentException.class, () -> managervide.enableObserver("emailObserver"));
	}

	@Test
	void emailObservernullEventTest() {
		EmailObserver emailObserver = new EmailObserver();
		//on test avec un event null et le test est reussi si erreur lancé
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

		// on crée un event de type thermometer avec un changement de température et on test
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
		//on test avec un event null et le test est reussi si erreur lancé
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

		// on crée un event de type thermometer avec un changement de température et on test
		DeviceEvent event2 = new DeviceEvent(
				EventTypeThermometer.TEMPERATURE_ABNORMAL,
				LocalDateTime.now(),
				1L,
				null,
				"Température anormale");
		assertDoesNotThrow(() -> alarmObserver.onEvent(event2));
	}

}