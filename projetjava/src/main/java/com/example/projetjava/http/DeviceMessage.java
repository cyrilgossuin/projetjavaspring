package com.example.projetjava.http;

//creation pour l'appelle dans la classe DeviceEventService, pour recuperer les infos du message recu par le controller
public record DeviceMessage(Long deviceId, double value) {}