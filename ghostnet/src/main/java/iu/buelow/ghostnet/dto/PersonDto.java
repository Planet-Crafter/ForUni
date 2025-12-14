package iu.buelow.ghostnet.dto;

/**
 * Data Transfer Object (DTO) zur Darstellung einer Person im GhostNet-System.
 * Wird verwendet, um meldende oder bergende Personen zwischen Backend und Frontend zu übertragen.
 * Enthält grundlegende Informationen wie Name und Telefonnummer.
 */
public class PersonDto {

    /** Eindeutige ID der Person */
    private Long id;

    /** Name der Person */
    private String name;

    /** Telefonnummer der Person (optional bei anonymer Meldung) */
    private String phoneNumber;

    /** No-Args Konstruktor für Jackson/Deserialisierung */
    public PersonDto() {
    }

    /**
     * Konstruktor zur Initialisierung aller Felder.
     *
     * @param id ID der Person
     * @param name Name der Person
     * @param phoneNumber Telefonnummer der Person
     */
    public PersonDto(Long id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) { 
        this.id = id; 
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
}
