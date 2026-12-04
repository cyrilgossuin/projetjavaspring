package com.example.projetjava;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.projetjava.visitor.DeviceStatutVisitor;
import com.example.projetjava.visitor.VisitorManager;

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

		System.out.println("=== RAPPORT VISITEUR ===");
		System.out.println(rapport);

		assertNotNull(rapport);
	}
	

}

