package net.aitoulahyan.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class Expedition {
    private final Colis colis;
    private final List<Troncon> itineraire = new ArrayList<>();
    private EtatExpedition etat = new Preparation();                          // STATE
    private final List<ExpeditionObserver> observers = new CopyOnWriteArrayList<>(); // OBSERVER

    public Expedition(Colis colis) { this.colis = Objects.requireNonNull(colis); }

    // ---- opérations déléguées à l'état ----
    public void ajouterTroncon(Troncon t) { etat.ajouterTroncon(this, t); }
    public void retirerTroncon(Troncon t) { etat.retirerTroncon(this, t); }
    public void expedier() { etat.expedier(this); }
    public void confirmerLivraison() { etat.confirmerLivraison(this); }

    // ---- métier ----
    public boolean estItineraireValide() {
        if (itineraire.isEmpty()) return false;
        for (int i = 0; i < itineraire.size() - 1; i++)
            if (!itineraire.get(i).getArrivee().equals(itineraire.get(i + 1).getDepart()))
                return false;
        return true;
    }

    /** Somme des coûts de tous les tronçons, options comprises. */
    public double estimerCout() {
        if (!estItineraireValide())
            throw new IllegalStateException("Itinéraire invalide : estimation indisponible");
        double total = 0;
        for (Troncon t : itineraire) total += t.cout(colis.getPoidsKg());
        return total;
    }

    // ---- observer ----
    public void abonner(ExpeditionObserver o) { observers.add(Objects.requireNonNull(o)); }
    public void desabonner(ExpeditionObserver o) { observers.remove(o); }

    private void notifier(String ancien, String nouveau) {
        for (ExpeditionObserver o : observers) o.onEtatChange(this, ancien, nouveau);
    }

    // ---- accès réservé aux états (même package) ----
    void changerEtat(EtatExpedition nouvel) {
        String ancien = etat.nom();
        etat = nouvel;
        notifier(ancien, nouvel.nom());   // notification uniquement après un changement réussi
    }
    void ajouterDirect(Troncon t) { itineraire.add(Objects.requireNonNull(t)); }
    void retirerDirect(Troncon t) { itineraire.remove(t); }

    public String getNomEtat() { return etat.nom(); }
    public Colis getColis() { return colis; }
    public List<Troncon> getItineraire() { return Collections.unmodifiableList(itineraire); }
}