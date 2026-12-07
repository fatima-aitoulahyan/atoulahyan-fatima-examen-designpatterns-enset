package net.aitoulahyan.model;

public class EnTransit implements EtatExpedition {
    @Override public String nom() { return "En transit"; }

    @Override public void confirmerLivraison(Expedition e) { e.changerEtat(new Livree()); }
}