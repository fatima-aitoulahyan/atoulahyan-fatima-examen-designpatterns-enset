package net.aitoulahyan.observer;

import net.aitoulahyan.model.Expedition;
import net.aitoulahyan.model.ExpeditionObserver;

import java.util.function.Consumer;

public class ServiceInfoClient implements ExpeditionObserver {
    private final Consumer<String> sortie;

    public ServiceInfoClient() { this(System.out::println); }
    public ServiceInfoClient(Consumer<String> sortie) { this.sortie = sortie; }

    @Override public void onEtatChange(Expedition e, String ancien, String nouveau) {
        sortie.accept("[Service client] Votre colis " + e.getColis().getReference() + " est maintenant : " + nouveau);
    }
}