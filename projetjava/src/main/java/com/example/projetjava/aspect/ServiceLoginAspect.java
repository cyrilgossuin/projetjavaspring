package com.example.projetjava.aspect;
/* pour voir qui est appelle et quand pendant l'execution
un peu comme si j'avais envie de mettre un print dans DeviceEvent pour 
debug et voir quand cette methode est appellee durant l'execution */

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect 
@Component 

public class ServiceLoginAspect {
  @Before("execution(* com.example.projetjava.service.*.*(..)) || " +
        "execution(* com.example.projetjava.observer.*.*(..)) || " +
        "execution(* com.example.projetjava.visitor.*.*(..))")
    public void afficherEtape(JoinPoint joinPoint) {
        System.out.println("[AOP] Exécution de : " + joinPoint.getSignature().getName());
    } // j'ai RIEN COMPRIS, adriano help me and thomas.
}
