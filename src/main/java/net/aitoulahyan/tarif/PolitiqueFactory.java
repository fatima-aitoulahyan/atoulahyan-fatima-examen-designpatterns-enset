package net.aitoulahyan.tarif;

public final class PolitiqueFactory {
    private PolitiqueFactory() {}

    public static PolitiqueTarifaire creer(String type) {
        return switch (type.toUpperCase()) {
            case "STANDARD" -> new TarifStandard();
            case "EXPRESS" -> new TarifExpress();
            case "ANCIEN" -> new AncienCalculateurAdapter(new AncienCalculateur());
            default -> throw new IllegalArgumentException("Politique inconnue : " + type);
        };
    }
}

