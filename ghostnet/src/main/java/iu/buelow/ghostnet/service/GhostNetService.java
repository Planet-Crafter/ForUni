package iu.buelow.ghostnet.service;

import iu.buelow.ghostnet.dto.GhostNetFullDto;
import iu.buelow.ghostnet.dto.GhostNetSimpleDto;
import iu.buelow.ghostnet.model.GhostNet;
import iu.buelow.ghostnet.model.GhostNetStatus;
import iu.buelow.ghostnet.model.Person;
import iu.buelow.ghostnet.model.NetSize;
import iu.buelow.ghostnet.repository.GhostNetRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

/**
 * Service-Klasse zur Verwaltung von Geisternetzen im GhostNet-System.
 * Beinhaltet die Geschäftslogik für das Melden, Abrufen, Zuweisen, Bergen, Verschollen-Melden und Löschen von Netzen.
 * Gibt nach außen ausschließlich DTOs zurück.
 */
@Service
public class GhostNetService {

    private final GhostNetRepository ghostNetRepository;
    private final PersonService personService;

    public GhostNetService(GhostNetRepository ghostNetRepository, PersonService personService) {
        this.ghostNetRepository = ghostNetRepository;
        this.personService = personService;
    }

    // --- DTO-Mapping ---
    public GhostNetSimpleDto toSimpleDto(GhostNet net) {
        return new GhostNetSimpleDto(
            net.getId(),
            net.getGpsCoordinates(),
            net.getEstimatedSize().name(),
            net.getStatus().name()
        );
    }

    public GhostNetFullDto toFullDto(GhostNet net) {
        return new GhostNetFullDto(
            net.getId(),
            net.getGpsCoordinates(),
            net.getStatus().name(),
            net.getEstimatedSize().name(),
            net.getReportingPerson() != null ? net.getReportingPerson().getName() : null,
            net.getReportingPerson() != null ? net.getReportingPerson().getPhoneNumber() : null,
            net.getRecoveringPerson() != null ? net.getRecoveringPerson().getName() : null,
            net.getRecoveringPerson() != null ? net.getRecoveringPerson().getPhoneNumber() : null,
            net.getMissingReportingPerson() != null ? net.getMissingReportingPerson().getName() : null,
            net.getMissingReportingPerson() != null ? net.getMissingReportingPerson().getPhoneNumber() : null
        );
    }

    // --- Listen / Abfragen ---
    public List<GhostNetSimpleDto> getUnassignedNets() {
        return ghostNetRepository.findByRecoveringPersonIsNull()
            .stream()
            .map(this::toSimpleDto)
            .toList();
    }

    public List<GhostNetSimpleDto> getNetsByRecoveringPerson(Long personId) {
        return ghostNetRepository.findByRecoveringPersonId(personId)
            .stream()
            .map(this::toSimpleDto)
            .toList();
    }

    public List<GhostNetFullDto> getAllNets() {
        return ghostNetRepository.findAll()
            .stream()
            .map(this::toFullDto)
            .toList();
    }

    public List<GhostNetSimpleDto> getNetsByStatusAsDto(String status) {
        return ghostNetRepository.findByStatus(GhostNetStatus.valueOf(status))
            .stream()
            .map(this::toSimpleDto)
            .toList();
    }

    public Optional<GhostNetFullDto> getNetById(Long id) {
        return ghostNetRepository.findById(id).map(this::toFullDto);
    }

    /**
     * Meldet ein neues Netz und speichert es in der Datenbank.
    * Meldende Person: Name Pflicht, Telefonnummer optional.
    * Gibt ein {@link GhostNetFullDto} zurück, das die gespeicherten Daten repräsentiert.
    */
    public GhostNetFullDto reportNet(String gpsCoordinates, NetSize size,
                                     String name, String phoneNumber) {

        GhostNet net = new GhostNet();
        net.setGpsCoordinates(gpsCoordinates);
        net.setEstimatedSize(size);
        net.setStatus(GhostNetStatus.GEMELDET);

        if (name != null && !name.isBlank()) {
            Person reportingPerson = personService.resolveReportingPerson(name, phoneNumber);
            net.setReportingPerson(reportingPerson);
        }

        return toFullDto(ghostNetRepository.save(net));
    }

    /**
     * Weist ein Netz einer bergenden Person zu.
     * Bergende Person: Name + Telefonnummer Pflicht.
     */
    public Optional<GhostNetFullDto> assignNetForRecovery(Long netId, String name, String phoneNumber) {
        if (name == null || name.isBlank() || phoneNumber == null || phoneNumber.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "Für die Eintragung für eine Bergung sind Name und Telefonnummer erforderlich.");
        }

        GhostNet net = ghostNetRepository.findById(netId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Netz nicht gefunden"));

        if (net.getRecoveringPerson() != null) {
            return Optional.empty();
        }

        Person recoveringPerson = personService.resolveRecoveringOrMissingPerson(name, phoneNumber);
        net.setRecoveringPerson(recoveringPerson);
        net.setStatus(GhostNetStatus.BERGUNG_BEVORSTEHEND);

        return Optional.of(toFullDto(ghostNetRepository.save(net)));
    }

    /**
     * Markiert ein Netz als geborgen.
     * Nur die zugeordnete bergende Person darf dies tun.
     */
    public GhostNetFullDto markNetAsRecovered(Long netId, String name, String phoneNumber) {
        GhostNet net = ghostNetRepository.findById(netId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Netz nicht gefunden"));

        Person recoveringPerson = net.getRecoveringPerson();
        if (recoveringPerson == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Keine bergende Person zugeordnet");
        }

        if (!recoveringPerson.getName().equals(name) ||
            !recoveringPerson.getPhoneNumber().equals(phoneNumber)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                "Nur die zugeordnete bergende Person darf das Netz als geborgen melden");
        }

        net.setStatus(GhostNetStatus.GEBORGEN);
        return toFullDto(ghostNetRepository.save(net));
    }

    /**
     * Markiert ein Netz als verschollen.
     * Verschollen melden: Name + Telefonnummer Pflicht.
     */
    public GhostNetFullDto markNetAsMissing(Long netId, String name, String phoneNumber) {
        if (name == null || name.isBlank() || phoneNumber == null || phoneNumber.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "Für das verschollen Melden sind Name und Telefonnummer erforderlich.");
        }

        GhostNet net = ghostNetRepository.findById(netId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Netz nicht gefunden"));

        Person missingReporter = personService.resolveRecoveringOrMissingPerson(name, phoneNumber);
        net.setStatus(GhostNetStatus.VERSCHOLLEN);
        net.setMissingReportingPerson(missingReporter);

        return toFullDto(ghostNetRepository.save(net));
    }

    // --- Admin / Wartung ---
    public void deleteNet(Long id) {
        ghostNetRepository.deleteById(id);
    }

    public void deleteAllNets() {
        ghostNetRepository.deleteAll();
    }
}
