package com.example.order.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Target all controller methods
    @Pointcut("execution(* com.example.order.controller..*(..))")
    public void controllerPointcut() {}

    @Around("controllerPointcut()")
    public Object logRequestAndResponse(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();

        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        Object[] args = joinPoint.getArgs();
        String requestJson = objectMapper.writeValueAsString(joinPoint.getArgs());

        // 🔹 Log Request
        logger.info("Request: {}.{}() with args = {}", className, methodName, requestJson);

        Object response;
        String responseJson;

        try {
            response = joinPoint.proceed();
            responseJson = objectMapper.writeValueAsString(response);
        } catch (Exception ex) {
            logger.error("Exception in {}.{}() : {}", className, methodName, ex.getMessage());
            throw ex;
        }

        long timeTaken = System.currentTimeMillis() - startTime;

        // 🔹 Log Response
        logger.info("Response: {}.{}() returned = {} ({} ms)",
                className, methodName, responseJson, timeTaken);

        return response;
    }
}