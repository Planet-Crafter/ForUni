package iu.buelow.ghostnet.dto;

/**
 * Data Transfer Object (DTO) zur vereinfachten Darstellung eines Geisternetzes.
 * Enthält Basisinformationen wie Standort, Größe und Status.
 */
public class GhostNetSimpleDto {

    /** Eindeutige ID des Geisternetzes */
    private Long id;

    /** GPS-Koordinaten des Fundorts */
    private String gpsCoordinates;

    /** Geschätzte Größe des Netzes (z. B. KLEIN, MITTEL, GROSS) */
    private String estimatedSize;

    /** Aktueller Status des Netzes (z. B. GEMELDET, BERGUNG_BEVORSTEHEND, GEBORGEN, VERSCHOLLEN) */
    private String status;

    /**
     * Konstruktor zur Initialisierung aller Felder.
     *
     * @param id ID des Geisternetzes
     * @param gpsCoordinates GPS-Koordinaten des Fundorts
     * @param estimatedSize Geschätzte Größe des Netzes
     * @param status Aktueller Status des Netzes
     */
    public GhostNetSimpleDto(Long id, String gpsCoordinates, String estimatedSize, String status) {
        this.id = id;
        this.gpsCoordinates = gpsCoordinates;
        this.estimatedSize = estimatedSize;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getGpsCoordinates() {
        return gpsCoordinates;
    }

    public String getEstimatedSize() {
        return estimatedSize;
    }

    public String getStatus() {
        return status;
    }
}
