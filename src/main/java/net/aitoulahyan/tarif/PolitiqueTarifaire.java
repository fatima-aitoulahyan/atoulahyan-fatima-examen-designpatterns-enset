package net.aitoulahyan.tarif;

public interface PolitiqueTarifaire {
    double calculer(double poidsKg, double distanceKm);
    String description();
}
