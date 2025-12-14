package iu.buelow.ghostnet.dto;

/**
 * Data Transfer Object (DTO) zur Eingabe von Personendaten.
 * Wird vom Frontend verwendet, um eine meldende oder bergende Person zu übermitteln.
 * Enthält nur die minimal erforderlichen Eingabefelder: Name und Telefonnummer.
 *
 * Wird z. B. in {@code POST /api/persons/resolve} oder {@code /resolve/recovery} verwendet.
 */
public class PersonInputDto {

    /** Name der Person (Pflichtfeld) */
    private String name;

    /** Telefonnummer der Person (optional bei anonymer Meldung) */
    private String phoneNumber;

    /**
     * Standard-Konstruktor für Deserialisierung.
     */
    public PersonInputDto() {}

    /**
     * Konstruktor zur Initialisierung beider Felder.
     *
     * @param name Name der Person
     * @param phoneNumber Telefonnummer der Person
     */
    public PersonInputDto(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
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
