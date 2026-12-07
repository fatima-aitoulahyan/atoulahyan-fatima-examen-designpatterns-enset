package net.aitoulahyan.tarif;

public abstract class OptionTarif implements PolitiqueTarifaire {
    protected final PolitiqueTarifaire decoree;

    protected OptionTarif(PolitiqueTarifaire decoree) { this.decoree = decoree; }

    protected abstract double supplement();
    protected abstract String nomOption();

    @Override public double calculer(double poidsKg, double distanceKm) {
        return decoree.calculer(poidsKg, distanceKm) + supplement();
    }
    @Override public String description() { return decoree.description() + " + " + nomOption(); }
}