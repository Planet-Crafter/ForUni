package iu.buelow.ghostnet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Entity-Klasse für ein Geisternetz im GhostNet-System.
 * Repräsentiert ein herrenloses Fischernetz mit Standort, Größe, Status
 * sowie Beziehungen zu meldenden,bergenden Personen und der Person die es als verschollen meldet.
 *
 * Wird in der Datenbanktabelle {@code ghostnets} gespeichert.
 */

@Entity
@Table(name = "ghostnets")
public class GhostNet {

    /** Eindeutige ID des Geisternetzes (automatisch generiert) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** GPS-Koordinaten des Fundorts (Pflichtfeld, darf nicht leer sein aber ohne valid. in dieser version) */
    @NotBlank(message = "GPS coordinates must not be blank")
    private String gpsCoordinates;

    /** Geschätzte Größe des Netzes (Pflichtfeld, Enum-Wert) */
    @NotNull(message = "Estimated size must be selected")
    @Enumerated(EnumType.STRING)
    private NetSize estimatedSize;

    /** Aktueller Status des Netzes (Pflichtfeld, Enum-Wert) */
    @NotNull(message = "Status must be selected")
    @Enumerated(EnumType.STRING)
    private GhostNetStatus status;

    /** Meldende Person (optional, kann anonym sein) */
    @ManyToOne
    @JoinColumn(name = "reporting_person_id")
    private Person reportingPerson;

    /** Bergende Person (optional, darf nur eine sein) */
    @ManyToOne
    @JoinColumn(name = "recovering_person_id")
    private Person recoveringPerson;

     /** Person, die das Netz als verschollen gemeldet hat (optional, fals nie verschollen) */
    @ManyToOne
    @JoinColumn(name = "missing_reporting_person_id")
    private Person missingReportingPerson;

    /**
     * Standard-Konstruktor für JPA.
     */
    public GhostNet() {}

    /**
     * Konstruktor zur Initialisierung aller Felder.
     *
     * @param gpsCoordinates GPS-Koordinaten des Fundorts
     * @param estimatedSize Geschätzte Größe
     * @param status Status des Netzes
     * @param reportingPerson Meldende Person
     * @param recoveringPerson Bergende Person
     * @param missingReportingPerson Person due es als verschollen gemeldet hat
     */
    public GhostNet(String gpsCoordinates, NetSize estimatedSize, GhostNetStatus status,
                    Person reportingPerson, Person recoveringPerson,Person missingReportingPerson) {
        this.gpsCoordinates = gpsCoordinates;
        this.estimatedSize = estimatedSize;
        this.status = status;
        this.reportingPerson = reportingPerson;
        this.recoveringPerson = recoveringPerson;
        this.missingReportingPerson = missingReportingPerson;
    }

    public Long getId() {
        return id;
    }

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

    public GhostNetStatus getStatus() {
        return status;
    }

    public void setStatus(GhostNetStatus status) {
        this.status = status;
    }

    public Person getReportingPerson() {
        return reportingPerson;
    }

    public void setReportingPerson(Person reportingPerson) {
        this.reportingPerson = reportingPerson;
    }

    public Person getRecoveringPerson() {
        return recoveringPerson;
    }

    public void setRecoveringPerson(Person recoveringPerson) {
        this.recoveringPerson = recoveringPerson;
    }

    public Person getMissingReportingPerson() {
        return missingReportingPerson;
    }

    public void setMissingReportingPerson(Person missingReportingPerson) {
        this.missingReportingPerson = missingReportingPerson;
    }

}
