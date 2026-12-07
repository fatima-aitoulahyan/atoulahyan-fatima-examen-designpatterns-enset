package net.aitoulahyan.aspect;

import net.aitoulahyan.security.AccessDeniedException;
import net.aitoulahyan.security.Role;
import net.aitoulahyan.security.SecurityContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class AccessControlAspect {

    @Pointcut("execution(public void net.aitoulahyan.model.Expedition.expedier())"
            + " || execution(public void net.aitoulahyan.model.Expedition.confirmerLivraison())")
    public void operationsSensibles() {}

    @Around("operationsSensibles()")
    public Object controler(ProceedingJoinPoint pjp) throws Throwable {
        if (!SecurityContext.aRole(Role.AGENT)) {
            throw new AccessDeniedException("Accès refusé à '" + pjp.getSignature().getName()
                    + "' : rôle AGENT requis");
        }
        return pjp.proceed();
    }
}