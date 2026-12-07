package net.aitoulahyan.model;

public class Preparation implements EtatExpedition {
    @Override public String nom() { return "Préparation"; }

    @Override public void ajouterTroncon(Expedition e, Troncon t) { e.ajouterDirect(t); }
    @Override public void retirerTroncon(Expedition e, Troncon t) { e.retirerDirect(t); }

    @Override public void expedier(Expedition e) {
        if (!e.estItineraireValide())
            throw new IllegalStateException("Itinéraire invalide : expédition impossible");
        e.changerEtat(new EnTransit());
    }
}

