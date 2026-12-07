package net.aitoulahyan.model;

public interface EtatExpedition {
    String nom();

    default void ajouterTroncon(Expedition e, Troncon t) { throw new OperationInterditeException("ajouterTroncon", nom()); }
    default void retirerTroncon(Expedition e, Troncon t) { throw new OperationInterditeException("retirerTroncon", nom()); }
    default void expedier(Expedition e) { throw new OperationInterditeException("expedier", nom()); }
    default void confirmerLivraison(Expedition e) { throw new OperationInterditeException("confirmerLivraison", nom()); }
}