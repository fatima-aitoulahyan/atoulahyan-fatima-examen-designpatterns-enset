package net.aitoulahyan.tarif;

public class ManutentionSpeciale extends OptionTarif {
    public ManutentionSpeciale(PolitiqueTarifaire p) { super(p); }
    @Override protected double supplement() { return 7; }
    @Override protected String nomOption() { return "manutention spéciale"; }
}
