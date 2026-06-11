package com.example.demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // Logger tanımını en sade ve hatasız haline getirdik
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    /**
     * BlogController içindeki tüm metotlar çalışmadan hemen önce devreye girer.
     */
    @Before("execution(* com.example.demo.BlogController.*(..))")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("AOP [BILGI]: '" + methodName + "' metodu calismak uzere, sistem tetiklendi.");
    }
}