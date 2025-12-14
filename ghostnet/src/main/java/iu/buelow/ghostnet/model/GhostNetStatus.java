package iu.buelow.ghostnet.model;

/**
 * Enum zur Darstellung des Status eines Geisternetzes im GhostNet-System.
 * Jeder Status beschreibt eine Phase im Lebenszyklus eines gemeldeten Netzes.
 */
public enum GhostNetStatus {

    /** Das Geisternetz wurde von einer Person gemeldet, aber noch nicht zur Bergung ausgewählt. */
    GEMELDET,

    /** Eine bergende Person hat sich für die Bergung eingetragen, die Bergung steht bevor. */
    BERGUNG_BEVORSTEHEND,

    /** Das Geisternetz wurde erfolgreich geborgen. */
    GEBORGEN,

    /** Das Geisternetz konnte am gemeldeten Standort nicht gefunden werden und gilt als verschollen. */
    VERSCHOLLEN
}
