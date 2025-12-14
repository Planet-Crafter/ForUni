package iu.buelow.ghostnet.repository;

import iu.buelow.ghostnet.model.GhostNet;
import iu.buelow.ghostnet.model.GhostNetStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository-Interface für die Datenbankzugriffe auf Geisternetze.
 * Erweitert {@link JpaRepository} und stellt Query-Methoden bereit.
 * Wird automatisch von Spring Data JPA implementiert.
 */
@Repository
public interface GhostNetRepository extends JpaRepository<GhostNet, Long> {

    /**
     * Sucht alle Geisternetze mit einem bestimmten Status.
     *
     * @param status Status des Netzes (z. B. GEMELDET, GEBORGEN)
     * @return Liste der passenden Geisternetze
     */
    List<GhostNet> findByStatus(GhostNetStatus status);


    /**
     * Sucht alle Geisternetze, die noch keiner bergenden Person zugewiesen sind.
     * 
     * TooMe: eventuell entfernen. findByStatus() könnte das übernehmen.
     * 
     * @return Liste unzugewiesener Geisternetze
     */
    List<GhostNet> findByRecoveringPersonIsNull();


    /**
     * Sucht alle Geisternetze, die von einer bestimmten Person geborgen werden.
     *
     * @param personId ID der bergenden Person
     * @return Liste der zugewiesenen Geisternetze
     */
    List<GhostNet> findByRecoveringPersonId(Long personId);
}
