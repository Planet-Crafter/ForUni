package iu.buelow.ghostnet.dto;

/**
 * Data Transfer Object (DTO) zur vollständigen Darstellung eines Geisternetzes.
 * Enthält alle relevanten Informationen über Standort, Status, Größe sowie
 * meldende,bergende und verschollen meldende Person.
 *
 * Temporäre Funktion zur Anzeige der Datenbank
 */
public class GhostNetFullDto {

    /** Eindeutige ID des Geisternetzes */
    private Long id;

    /** GPS-Koordinaten des Fundorts */
    private String gpsCoordinates;

    /** Aktueller Status des Netzes (z. B. GEMELDET, GEBORGEN) */
    private String status;

    /** Geschätzte Größe des Netzes (z. B. KLEIN, MITTEL, GROSS) */
    private String estimatedSize;

    /** Name der meldenden Person (optional bei anonymer Meldung) */
    private String reportingName;

    /** Telefonnummer der meldenden Person (optional bei anonymer Meldung) */
    private String reportingPhone;

    /** Name der bergenden Person (falls zugewiesen) */
    private String recoveringName;

    /** Telefonnummer der bergenden Person (falls zugewiesen) */
    private String recoveringPhone;

    /** Name der Person, die das Netz als verschollen meldet */
    private String missingReportingName;

    /** Telefonnummer der Person, die das Netz als verschollen meldet */
    private String missingReportingPhone;

    /**
     * Konstruktor zur Initialisierung aller Felder.
     *
     * @param id ID des Geisternetzes
     * @param gpsCoordinates GPS-Koordinaten
     * @param status Status des Netzes
     * @param estimatedSize Geschätzte Größe
     * @param reportingName Name der meldenden Person
     * @param reportingPhone Telefonnummer der meldenden Person
     * @param recoveringName Name der bergenden Person
     * @param recoveringPhone Telefonnummer der bergenden Person
     * @param missingReportingName Name der Person die verschollen Meldet
     * @param missingReportingPhone Telefonnummer der Person die verschollen Meldet
     */
    public GhostNetFullDto(Long id, String gpsCoordinates, String status, String estimatedSize,
                           String reportingName, String reportingPhone,
                           String recoveringName, String recoveringPhone,
                           String missingReportingName, String missingReportingPhone) {
        this.id = id;
        this.gpsCoordinates = gpsCoordinates;
        this.status = status;
        this.estimatedSize = estimatedSize;
        this.reportingName = reportingName;
        this.reportingPhone = reportingPhone;
        this.recoveringName = recoveringName;
        this.recoveringPhone = recoveringPhone;
        this.missingReportingName = missingReportingName;
        this.missingReportingPhone = missingReportingPhone;
    }

    public Long getId() {
        return id;
    }

    public String getGpsCoordinates() {
        return gpsCoordinates;
    }

    public String getStatus() {
        return status;
    }

    public String getEstimatedSize() {
        return estimatedSize;
    }

    public String getReportingName() {
        return reportingName;
    }

    public String getReportingPhone() {
        return reportingPhone;
    }

    public String getRecoveringName() {
        return recoveringName;
    }

    public String getRecoveringPhone() {
        return recoveringPhone;
    }

    public String getMissingReportingName() {
        return missingReportingName;
    }

    public String getMissingReportingPhone() {
        return missingReportingPhone;
    }
}
