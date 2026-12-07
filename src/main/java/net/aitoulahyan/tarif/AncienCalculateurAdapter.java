package net.aitoulahyan.tarif;

public class AncienCalculateurAdapter implements PolitiqueTarifaire {
    private final AncienCalculateur ancien;

    public AncienCalculateurAdapter(AncienCalculateur ancien) { this.ancien = ancien; }

    @Override public double calculer(double poidsKg, double distanceKm) {
        int grammes = (int) Math.round(poidsKg * 1000);       // arrondi au gramme le plus proche
        return ancien.prixCentimes(grammes, distanceKm) / 100.0; // centimes -> DH
    }
    @Override public String description() { return "Ancien calculateur"; }
}
