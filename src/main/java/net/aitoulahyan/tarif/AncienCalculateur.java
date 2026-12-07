package net.aitoulahyan.tarif;

public class AncienCalculateur {
    public long prixCentimes(int poidsGrammes, double distanceKm) {
        return Math.round(500 + 8 * distanceKm + 0.15 * poidsGrammes);
    }
}
