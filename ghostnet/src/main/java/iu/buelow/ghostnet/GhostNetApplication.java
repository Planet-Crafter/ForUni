package iu.buelow.ghostnet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Einstiegspunkt der GhostNet-Webanwendung.
 * Initialisiert den Spring Boot Application Context und startet den eingebetteten Webserver.
 */
@SpringBootApplication
public class GhostNetApplication {

    /**
     * Main-Methode zum Starten der Anwendung.
     *
     * @param args Kommandozeilenargumente
     */
    public static void main(String[] args) {
        SpringApplication.run(GhostNetApplication.class, args);
    }
}
