package iu.buelow.ghostnet.service;

import iu.buelow.ghostnet.dto.PersonDto;
import iu.buelow.ghostnet.dto.PersonInputDto;
import iu.buelow.ghostnet.model.Person;
import iu.buelow.ghostnet.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // DTO-Umwandlung
    public PersonDto toDto(Person person) {
        return new PersonDto(
            person.getId(),
            person.getName(),
            person.getPhoneNumber()
        );
    }

    public List<PersonDto> getAllPersonsAsDto() {
        return personRepository.findAll().stream()
            .map(this::toDto)
            .toList();
    }

    public Optional<PersonDto> getPersonDtoById(Long id) {
        return personRepository.findById(id).map(this::toDto);
    }

    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }

    public void deleteAllPersons() {
        personRepository.deleteAll();
    }

    // Suche nur über Name + Telefonnummer
    public Optional<Person> findByNameAndPhoneNumber(String name, String phoneNumber) {
        return personRepository.findByNameAndPhoneNumber(name, phoneNumber);
    }

    /**
     * Meldende Person: Name Pflicht, Telefonnummer optional.
     * - Wenn Telefonnummer fehlt → immer neuen Eintrag anlegen.
     * - Wenn Telefonnummer angegeben → Suche nach Name + Telefonnummer.
     */
    public Person resolveReportingPerson(String name, String phoneNumber) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name darf nicht leer sein");
        }

        if (phoneNumber == null || phoneNumber.isBlank()) {
            // Telefonnummer fehlt → immer neuen Eintrag anlegen
            return personRepository.save(new Person(name, null));
        } else {
            // Suche nach Name + Telefonnummer
            return findByNameAndPhoneNumber(name, phoneNumber)
                .orElseGet(() -> personRepository.save(new Person(name, phoneNumber)));
        }
    }

    /**
     * Bergende Person oder Verschollen-Meldung: Name + Telefonnummer Pflicht.
     */
    public Person resolveRecoveringOrMissingPerson(String name, String phoneNumber) {
        if (name == null || name.isBlank() || phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Name und Telefonnummer sind Pflicht");
        }

        return findByNameAndPhoneNumber(name, phoneNumber)
            .orElseGet(() -> personRepository.save(new Person(name, phoneNumber)));
    }

    // Methode für DTO
    public Person resolvePerson(PersonInputDto dto) {
        return resolveReportingPerson(dto.getName(), dto.getPhoneNumber());
    }
}
