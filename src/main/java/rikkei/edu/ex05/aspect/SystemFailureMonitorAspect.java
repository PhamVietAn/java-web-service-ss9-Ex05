package rikkei.edu.ex05.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Aspect
@Component
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* *..OrderService.createOrder(..))",
            throwing = "ex"
    )
    public void monitorSystemFailure(JoinPoint joinPoint, Throwable ex) {

        try {
            String requestId = UUID.randomUUID().toString();
            MDC.put("requestId", requestId);

            log.error(
                    "SYSTEM_FAILURE | method={} | requestId={} | message={}",
                    joinPoint.getSignature().toShortString(),
                    requestId,
                    ex.getMessage(),
                    ex
            );

        } finally {
            MDC.clear();
        }

    }

}