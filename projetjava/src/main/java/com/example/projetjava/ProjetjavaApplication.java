package com.example.projetjava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProjetjavaApplication {

	public static void main(String[] args) {
		System.out.println("Nous ne sommes pas dans Spring"); //avant debut de app Spring
		SpringApplication.run(ProjetjavaApplication.class, args);
		System.out.println("Execution terminee, à bientôt!");
	}

}
