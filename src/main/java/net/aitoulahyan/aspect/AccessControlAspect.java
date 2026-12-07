package net.aitoulahyan.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

import javax.management.relation.Role;
import java.nio.file.AccessDeniedException;

@Aspect
public class AccessControlAspect {

    @Pointcut("execution(public void com.enset.expedition.model.Expedition.expedier())"
            + " || execution(public void com.enset.expedition.model.Expedition.confirmerLivraison())")
    public void operationsSensibles() {}

    @Around("operationsSensibles()")
    public Object controler(ProceedingJoinPoint pjp) throws Throwable {
        if (!SecurityContext.aRole(Role.AGENT)) {
            // refus AVANT proceed() : aucun changement d'état possible
            throw new AccessDeniedException("Accès refusé à '" + pjp.getSignature().getName()
                    + "' : rôle AGENT requis");
        }
        return pjp.proceed();
    }
}