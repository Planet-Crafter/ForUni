package iu.buelow.ghostnet.model;

/**
 * Enum zur Darstellung der geschätzten Größe eines Geisternetzes.
 * Wird beim Melden eines Netzes verwendet, um den Umfang grob zu klassifizieren.
 * Vorerst Testgrößen. Später realistische Werte einfügen.
 */
public enum NetSize {

    /** Kleines Netz */
    KLEIN,

    /** Mittleres Netz */
    MITTEL,

    /** Großes Netz */
    GROSS
}
