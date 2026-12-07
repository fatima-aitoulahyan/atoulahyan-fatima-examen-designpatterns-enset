package net.aitoulahyan.model;

public class OperationInterditeException extends IllegalStateException {
    public OperationInterditeException(String operation, String etat) {
        super("Opération '" + operation + "' interdite dans l'état '" + etat + "'");
    }
}
