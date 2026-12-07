package net.aitoulahyan.model;

import java.util.Objects;

public class Site {
    private final String code;
    private final String nom;
    private final TypeSite type;

    public Site(String code, String nom, TypeSite type) {
        this.code = Objects.requireNonNull(code, "code");
        this.nom = Objects.requireNonNull(nom, "nom");
        this.type = Objects.requireNonNull(type, "type");
    }

    public String getCode() { return code; }
    public String getNom() { return nom; }
    public TypeSite getType() { return type; }

    @Override public boolean equals(Object o) {
        return o instanceof Site s && s.code.equals(code);
    }
    @Override public int hashCode() { return code.hashCode(); }
    @Override public String toString() { return nom + " (" + type + ")"; }
}
