package net.aitoulahyan.security;

public final class SecurityContext {
    private static volatile Utilisateur courant;
    private SecurityContext() {}

    public static void connecter(Utilisateur u) { courant = u; }
    public static void deconnecter() { courant = null; }
    public static Utilisateur getUtilisateur() { return courant; }
    public static boolean aRole(Role r) { return courant != null && courant.role() == r; }
}
