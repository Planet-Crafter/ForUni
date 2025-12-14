package iu.buelow.ghostnet.controller;

import iu.buelow.ghostnet.dto.PersonDto;
import iu.buelow.ghostnet.dto.PersonInputDto;
import iu.buelow.ghostnet.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST-Controller zur Verwaltung von Personen.
 * Stellt Endpunkte bereit für das Erfassen, Abrufen und Löschen von Personen.
 *
 * Basis-URL: /api/persons
 * Cross-Origin erlaubt für http://localhost:3000 (Frontend)
 */
@RestController
@RequestMapping("/api/persons")
@CrossOrigin(origins = "http://localhost:3000")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    /**
     * Liefert alle Personen als DTOs.
     */
    @GetMapping
    public List<PersonDto> getAllPersons() {
        return personService.getAllPersonsAsDto();
    }

    /**
     * Liefert eine einzelne Person anhand ihrer ID.
     *
     * @param id ID der Person
     * @return Person-DTO oder 404, falls nicht gefunden
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getPersonById(@PathVariable Long id) {
        return personService.getPersonDtoById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body(Map.of("error", "Person nicht gefunden")));
    }

    /**
     * Meldende Person auflösen oder erstellen.
     * Name Pflicht, Telefonnummer optional.
     */
    @PostMapping("/resolve/reporting")
    public ResponseEntity<PersonDto> resolveReportingPerson(@RequestBody PersonInputDto dto) {
        return ResponseEntity.ok(
            personService.toDto(personService.resolveReportingPerson(dto.getName(), dto.getPhoneNumber()))
        );
    }

    /**
     * Bergende Person auflösen oder erstellen.
     * Name + Telefonnummer Pflicht.
     */
    @PostMapping("/resolve/recovering")
    public ResponseEntity<?> resolveRecoveringPerson(@RequestBody PersonInputDto dto) {
        try {
            return ResponseEntity.ok(
                personService.toDto(personService.resolveRecoveringOrMissingPerson(dto.getName(), dto.getPhoneNumber()))
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Person für Verschollen-Meldung auflösen oder erstellen.
     * Name + Telefonnummer Pflicht.
     */
    @PostMapping("/resolve/missing")
    public ResponseEntity<?> resolveMissingPerson(@RequestBody PersonInputDto dto) {
        try {
            return ResponseEntity.ok(
                personService.toDto(personService.resolveRecoveringOrMissingPerson(dto.getName(), dto.getPhoneNumber()))
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Löscht eine einzelne Person anhand ihrer ID.
     */
    @DeleteMapping("/{id}")
    public void deletePerson(@PathVariable Long id) {
        personService.deletePerson(id);
    }

    /**
     * Löscht alle Personen im System.
     */
    @DeleteMapping("/delete/all")
    public void deleteAllPersons() {
        personService.deleteAllPersons();
    }
}
