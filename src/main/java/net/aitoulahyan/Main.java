package net.aitoulahyan;

import net.aitoulahyan.aspect.JournalisationAspect;
import net.aitoulahyan.model.*;
import net.aitoulahyan.observer.ServiceInfoClient;
import net.aitoulahyan.observer.TableauDeBord;
import net.aitoulahyan.security.Role;
import net.aitoulahyan.security.SecurityContext;
import net.aitoulahyan.security.Utilisateur;
import net.aitoulahyan.tarif.*;

/** Démonstration console (captures d'écran pour le rapport). */
public class Main {
    public static void main(String[] args) {
        Site casa = new Site("CAS", "Casablanca", TypeSite.DEPOT);
        Site rabat = new Site("RAB", "Rabat", TypeSite.CENTRE_TRI);
        Site kenitra = new Site("KEN", "Kénitra", TypeSite.POINT_RELAIS);

        Expedition exp = new Expedition(new Colis("COL-001", 10));
        TableauDeBord dashboard = new TableauDeBord();
        ServiceInfoClient service = new ServiceInfoClient();
        exp.abonner(dashboard);
        exp.abonner(service);

        Troncon t1 = new Troncon(casa, rabat, 90, new TarifStandard());
        Troncon t2 = new Troncon(rabat, kenitra, 45, new TarifStandard());
        exp.ajouterTroncon(t1);
        exp.ajouterTroncon(t2);

        System.out.println("=== 1. Coût standard : " + exp.estimerCout() + " DH (attendu 50.8)");

        t1.ajouterOption(SuiviRenforce::new);
        t2.ajouterOption(ManutentionSpeciale::new);
        System.out.println("=== 2. Avec options (+3, +7) : " + exp.estimerCout() + " DH (attendu 60.8)");

        t1.setPolitique(new TarifExpress());
        System.out.println("=== 3. T1 en express : " + exp.estimerCout() + " DH");

        t2.setPolitique(new AncienCalculateurAdapter(new AncienCalculateur()));
        System.out.println("=== 4. T2 via ancien calculateur : " + exp.estimerCout() + " DH");

        System.out.println("=== 5. Expédier sans rôle AGENT");
        SecurityContext.connecter(new Utilisateur("client1", Role.CLIENT));
        essayer(exp::expedier);
        System.out.println("État : " + exp.getNomEtat());

        System.out.println("=== 6. Expédier en AGENT");
        SecurityContext.connecter(new Utilisateur("agent1", Role.AGENT));
        essayer(exp::expedier);

        System.out.println("=== 7. Modifier l'itinéraire en transit (refusé)");
        essayer(() -> exp.ajouterTroncon(t1));

        System.out.println("=== 8. Désabonnement du service client puis livraison");
        exp.desabonner(service);
        essayer(exp::confirmerLivraison);
        System.out.println("État final : " + exp.getNomEtat());

        System.out.println("=== 9. Expédier une expédition déjà livrée (refusé)");
        essayer(exp::expedier);

        System.out.println("\n=== JOURNAL (aspect) ===");
        JournalisationAspect.getEntrees().forEach(System.out::println);
    }

    private static void essayer(Runnable r) {
        try { r.run(); }
        catch (RuntimeException e) { System.out.println("REFUSÉ -> " + e.getClass().getSimpleName() + " : " + e.getMessage()); }
    }
}
