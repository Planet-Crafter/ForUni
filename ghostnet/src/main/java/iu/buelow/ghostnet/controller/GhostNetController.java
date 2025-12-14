package iu.buelow.ghostnet.controller;

import iu.buelow.ghostnet.dto.GhostNetFullDto;
import iu.buelow.ghostnet.dto.GhostNetReportDto;
import iu.buelow.ghostnet.dto.GhostNetSimpleDto;
import iu.buelow.ghostnet.dto.PersonDto;
import iu.buelow.ghostnet.service.GhostNetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST-Controller für die Verwaltung von Geisternetzen.
 * Stellt Endpunkte bereit zum Melden, Abrufen, Zuweisen, Bergen und Löschen von Geisternetzen.
 * Kommuniziert mit dem Frontend über JSON und delegiert die Geschäftslogik an {@link GhostNetService}.
 *
 * Basis-URL: /api/nets
 * Cross-Origin erlaubt für http://localhost:3000 (Frontend)
 */
@RestController
@RequestMapping("/api/nets")
@CrossOrigin(origins = "http://localhost:3000")
public class GhostNetController {

    private final GhostNetService ghostNetService;

    public GhostNetController(GhostNetService ghostNetService) {
        this.ghostNetService = ghostNetService;
    }

    // --- Abfragen ---
    @GetMapping("/recovering/{personId}")
    public List<GhostNetSimpleDto> getSimpleNetsByRecoveringPerson(@PathVariable Long personId) {
        return ghostNetService.getNetsByRecoveringPerson(personId);
    }

    @GetMapping
    public List<GhostNetFullDto> getAllNets() {
        return ghostNetService.getAllNets();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getNetById(@PathVariable Long id) {
        Optional<GhostNetFullDto> net = ghostNetService.getNetById(id);
        return net.<ResponseEntity<?>>map(ResponseEntity::ok)
                  .orElseGet(() -> ResponseEntity.status(404).body("Netz nicht gefunden"));
    }

    @GetMapping("/status/{status}")
    public List<GhostNetSimpleDto> getNetsByStatus(@PathVariable String status) {
        return ghostNetService.getNetsByStatusAsDto(status);
    }

    @GetMapping("/unassigned")
    public List<GhostNetSimpleDto> getUnassignedNets() {
        return ghostNetService.getUnassignedNets();
    }

    // --- Fachlogik ---
    @PostMapping("/report")
    public GhostNetFullDto reportNet(@RequestBody GhostNetReportDto dto) {
        return ghostNetService.reportNet(
            dto.getGpsCoordinates(),
            dto.getEstimatedSize(),
            dto.getPersonName(),
            dto.getPhoneNumber()
        );
    }

    @PutMapping("/{id}/assign")
    public Optional<GhostNetFullDto> assignNet(@PathVariable Long id, @RequestBody PersonDto dto) {
        return ghostNetService.assignNetForRecovery(id, dto.getName(), dto.getPhoneNumber());
    }

    @PutMapping("/{id}/recover")
    public ResponseEntity<GhostNetFullDto> markAsRecovered(@PathVariable Long id, @RequestBody PersonDto dto) {
        GhostNetFullDto net = ghostNetService.markNetAsRecovered(id, dto.getName(), dto.getPhoneNumber());
        return ResponseEntity.ok(net);
    }

    @PutMapping("/{id}/missing")
    public ResponseEntity<GhostNetFullDto> markAsMissing(@PathVariable Long id, @RequestBody PersonDto dto) {
        GhostNetFullDto net = ghostNetService.markNetAsMissing(id, dto.getName(), dto.getPhoneNumber());
        return ResponseEntity.ok(net);
    }

    // --- Admin / Wartung ---
    @DeleteMapping("/{id}")
    public void deleteNet(@PathVariable Long id) {
        ghostNetService.deleteNet(id);
    }

    @DeleteMapping("/delete/all")
    public void deleteAllNets() {
        ghostNetService.deleteAllNets();
    }
}
