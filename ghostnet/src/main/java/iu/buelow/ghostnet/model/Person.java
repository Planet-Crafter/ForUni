package iu.buelow.ghostnet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.List;

/**
 * Spring Data JPA---
 * Entity-Klasse zur Darstellung einer natürlichen Person im GhostNet-System.
 * Meldende Personen dürfen anonym sein (nur Name), bergende Personen oder Personen,
 * die ein Netz verschollen melden, müssen Name und Telefonnummer angeben.
 *
 * Wird in der Datenbanktabelle {@code persons} gespeichert.
 */
@Entity
@Table(name = "persons")
public class Person {

    /** Eindeutige ID der Person (automatisch generiert) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Name der Person (Pflichtfeld, darf nicht leer sein) */
    @NotBlank(message = "Name must not be blank")
    private String name;

    /**
     * Telefonnummer der Person.
     * Darf null sein (bei anonymen Meldungen).
     * Wenn gesetzt, muss im internationalen Format (+ und 8–15 Ziffern) vorliegen.
     */
    @Column(nullable = true)
    @Pattern(
        regexp = "^\\+[1-9][0-9]{7,14}$",
        message = "Phone number must be in international format starting with + and 8–15 digits"
    )
    private String phoneNumber;

    /**
     * Liste der Geisternetze, die dieser Person (als bergende Person) zugewiesen wurden.
     * Ein Netz darf nur einer bergenden Person zugeordnet sein.
     */
    @OneToMany(mappedBy = "recoveringPerson")
    private List<GhostNet> assignedNets;

    /** Standard-Konstruktor für JPA */
    public Person() {}

    /** Konstruktor zur Initialisierung der Felder */
    public Person(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Getter/Setter
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<GhostNet> getAssignedNets() {
        return assignedNets;
    }
    public void setAssignedNets(List<GhostNet> assignedNets) {
        this.assignedNets = assignedNets;
    }
}
