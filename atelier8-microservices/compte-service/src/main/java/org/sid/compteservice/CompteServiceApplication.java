package org.sid.compteservice;

import java.time.LocalDate;

import org.sid.compteservice.entities.Compte;
import org.sid.compteservice.enums.TypeCompte;
import org.sid.compteservice.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Atelier 8 : point d'entree du micro-service compte-service.
 *
 * Le CommandLineRunner insere trois comptes de demonstration au demarrage,
 * ce qui permet de verifier le bon fonctionnement de la couche JPA et de la
 * base H2 (console disponible sur /h2-console).
 */
@SpringBootApplication
public class CompteServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompteServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {

            compteRepository.save(new Compte(null, 98000, LocalDate.now(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, 12000, LocalDate.now(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, 2100, LocalDate.now(), TypeCompte.COURANT));

            compteRepository.findAll().forEach(cp -> {
                System.out.println(cp.getType());
                System.out.println(cp.getSolde());
            });
        };
    }
}
