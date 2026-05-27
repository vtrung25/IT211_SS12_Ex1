package org.example.ex_01.aspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {
    @Before(
            "execution(* org.example.ex_01.controller.*.*(..))"
    )
    public void beforeController(
            JoinPoint joinPoint
    ){

        System.out.println(
                "Method: "
                        +joinPoint.getSignature().getName()
        );

        System.out.println(
                "Arguments: "
                        + Arrays.toString(
                        joinPoint.getArgs()
                )
        );
    }

    @AfterReturning(
            value="execution(* org.example.ex_01.service.*.*(..))",
            returning="result"
    )
    public void afterService(
            JoinPoint joinPoint,
            Object result
    ){

        System.out.println(
                "Service: "
                        +joinPoint.getSignature().getName()
        );

        System.out.println(
                "Return: "
                        +result
        );

    }

    @Around(
            "execution(* org.example.ex_01.controller.*.*(..))"
    )
    public Object measureTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable{

        long start=System.currentTimeMillis();

        Object result=joinPoint.proceed();

        long end=System.currentTimeMillis();

        System.out.println(
                joinPoint.getSignature().getName()
                        +" executed in "
                        +(end-start)
                        +" ms"
        );

        return result;

    }

}
