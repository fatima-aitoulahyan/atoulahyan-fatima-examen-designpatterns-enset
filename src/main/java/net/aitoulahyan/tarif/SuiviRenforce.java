package net.aitoulahyan.tarif;

public class SuiviRenforce extends OptionTarif {
    public SuiviRenforce(PolitiqueTarifaire p) { super(p); }
    @Override protected double supplement() { return 3; }
    @Override protected String nomOption() { return "suivi renforcé"; }
}
