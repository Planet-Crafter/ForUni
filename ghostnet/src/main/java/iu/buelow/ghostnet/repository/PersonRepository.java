package iu.buelow.ghostnet.repository;

import iu.buelow.ghostnet.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository-Interface für die Datenbankzugriffe auf Personen im GhostNet-System.
 * Erweitert {@link JpaRepository} und stellt Query-Methoden bereit.
 * Wird automatisch von Spring Data JPA implementiert.
 */
@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    /**
     * Sucht eine Person anhand von Name und Telefonnummer.
     * Wird verwendet zur "eindeutigen" Identifikation, z. B. bei Bergung oder Verschollen-Meldung. Für dieses Projekt ausreichned.
     *
     * @param name Name der Person
     * @param phoneNumber Telefonnummer der Person
     * @return Optional mit passender Person oder leer
     */
    Optional<Person> findByNameAndPhoneNumber(String name, String phoneNumber);

    


    
}
