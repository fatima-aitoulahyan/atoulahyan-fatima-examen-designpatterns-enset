package net.aitoulahyan.observer;

import net.aitoulahyan.model.Expedition;
import net.aitoulahyan.model.ExpeditionObserver;

import java.util.function.Consumer;

public class TableauDeBord implements ExpeditionObserver {
    private final Consumer<String> sortie;

    public TableauDeBord() { this(System.out::println); }
    public TableauDeBord(Consumer<String> sortie) { this.sortie = sortie; }

    @Override public void onEtatChange(Expedition e, String ancien, String nouveau) {
        sortie.accept("[Tableau de bord] " + e.getColis().getReference() + " : " + ancien + " -> " + nouveau);
    }
}