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

}
