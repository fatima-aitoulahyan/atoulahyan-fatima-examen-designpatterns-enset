package net.aitoulahyan.model;


import net.aitoulahyan.tarif.PolitiqueTarifaire;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.UnaryOperator;

public class Troncon {
    private final Site depart;
    private final Site arrivee;
    private final double distanceKm;
    private PolitiqueTarifaire politique;                       // STRATEGY
    private final List<UnaryOperator<PolitiqueTarifaire>> options = new ArrayList<>(); // DECORATOR

    public Troncon(Site depart, Site arrivee, double distanceKm, PolitiqueTarifaire politique) {
        if (!(distanceKm > 0))
            throw new IllegalArgumentException("La distance doit être strictement positive");
        this.depart = Objects.requireNonNull(depart);
        this.arrivee = Objects.requireNonNull(arrivee);
        this.distanceKm = distanceKm;
        this.politique = Objects.requireNonNull(politique);
    }

    /** Remplace la politique de base ; les options déjà ajoutées sont conservées. */
    public void setPolitique(PolitiqueTarifaire politique) {
        this.politique = Objects.requireNonNull(politique);
    }

    /** Ajoute dynamiquement une option cumulable, ex : t.ajouterOption(SuiviRenforce::new). */
    public void ajouterOption(UnaryOperator<PolitiqueTarifaire> option) {
        options.add(Objects.requireNonNull(option));
    }

    public PolitiqueTarifaire getPolitiqueEffective() {
        PolitiqueTarifaire p = politique;
        for (UnaryOperator<PolitiqueTarifaire> o : options) p = o.apply(p);
        return p;
    }

    public double cout(double poidsKg) {
        return getPolitiqueEffective().calculer(poidsKg, distanceKm);
    }

    public Site getDepart() { return depart; }
    public Site getArrivee() { return arrivee; }
    public double getDistanceKm() { return distanceKm; }
}

