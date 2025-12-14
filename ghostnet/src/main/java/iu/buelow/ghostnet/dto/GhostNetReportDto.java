package iu.buelow.ghostnet.dto;

import iu.buelow.ghostnet.model.NetSize;

/**
 * Data Transfer Object (DTO) für das Melden eines neuen Geisternetzes.
 * Wird vom Frontend an das Backend übermittelt, um ein Netz zu erfassen.
 * Enthält Standort, Größe sowie die meldende Person.
 *
 * Wird typischerweise in {@code POST /api/nets/report} verwendet.
 */
public class GhostNetReportDto {

    /** GPS-Koordinaten des Fundorts */
    private String gpsCoordinates;

    /** Geschätzte Größe des Netzes (z. B. KLEIN, MITTEL, GROSS) */
    private NetSize estimatedSize;

    /** Name der meldenden Person (optional bei anonymer Meldung) */
    private String personName;

    /** Telefonnummer der meldenden Person (optional bei anonymer Meldung) */
    private String phoneNumber;

    /** Standard-Konstruktor für Deserialisierung */
    public GhostNetReportDto() {}

    public String getGpsCoordinates() {
        return gpsCoordinates;
    }

    public void setGpsCoordinates(String gpsCoordinates) {
        this.gpsCoordinates = gpsCoordinates;
    }

    public NetSize getEstimatedSize() {
        return estimatedSize;
    }

    public void setEstimatedSize(NetSize estimatedSize) {
        this.estimatedSize = estimatedSize;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
