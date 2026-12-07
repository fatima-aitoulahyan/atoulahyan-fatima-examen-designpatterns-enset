package net.aitoulahyan.aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.DeclarePrecedence;
import org.aspectj.lang.annotation.Pointcut;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

@Aspect
@DeclarePrecedence("com.enset.expedition.aspect.JournalisationAspect, com.enset.expedition.aspect.AccessControlAspect")
public class JournalisationAspect {

    private static final Logger LOG = Logger.getLogger("journal");
    private static final List<String> ENTREES = new CopyOnWriteArrayList<>();

    static {
        try {
            FileHandler fh = new FileHandler("journal.log", true);
            fh.setFormatter(new SimpleFormatter());
            LOG.addHandler(fh);
        } catch (Exception ignored) { /* journal fichier optionnel */ }
    }

    @Pointcut("(execution(* com.enset.expedition.model..*.*(..)) || execution(* com.enset.expedition.tarif..*.*(..)))"
            + " && !within(com.enset.expedition.aspect..*)")
    public void methodesDuModele() {}

    @Around("methodesDuModele()")
    public Object journaliser(ProceedingJoinPoint pjp) throws Throwable {
        String methode = pjp.getSignature().getDeclaringType().getSimpleName()
                + "." + pjp.getSignature().getName();
        try {
            Object resultat = pjp.proceed();
            enregistrer(methode + " -> SUCCES");
            return resultat;
        } catch (Throwable t) {
            enregistrer(methode + " -> EXCEPTION " + t.getClass().getSimpleName() + " : " + t.getMessage());
            throw t;
        }
    }

    private static void enregistrer(String message) {
        ENTREES.add(message);
        LOG.info(message);
    }

    public static List<String> getEntrees() { return ENTREES; }
    public static void vider() { ENTREES.clear(); }
}
