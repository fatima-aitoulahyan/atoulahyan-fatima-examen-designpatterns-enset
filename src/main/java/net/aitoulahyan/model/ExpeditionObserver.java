package net.aitoulahyan.model;

public interface ExpeditionObserver {
    void onEtatChange(Expedition expedition, String ancienEtat, String nouvelEtat);
}

