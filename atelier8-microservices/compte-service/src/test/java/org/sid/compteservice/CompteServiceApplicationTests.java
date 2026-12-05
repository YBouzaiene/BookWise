package org.sid.compteservice;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.sid.compteservice.entities.Compte;
import org.sid.compteservice.enums.TypeCompte;
import org.sid.compteservice.repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Atelier 8 : test d'integration du micro-service.
 * Verifie que le contexte Spring demarre et que le CommandLineRunner a
 * insere les comptes de demonstration dans H2.
 */
@SpringBootTest
class CompteServiceApplicationTests {

    @Autowired
    private CompteRepository compteRepository;

    @Test
    void contextLoadsAndDemoDataIsInserted() {
        assertThat(compteRepository.findAll()).isNotEmpty();
    }

    @Test
    void crudOperationsWork() {
        Compte saved = compteRepository.save(
                new Compte(null, 5000, java.time.LocalDate.now(), TypeCompte.EPARGNE));

        assertThat(saved.getCode()).isNotNull();

        Compte found = compteRepository.findById(saved.getCode()).orElseThrow();
        assertThat(found.getSolde()).isEqualTo(5000);

        long countBefore = compteRepository.count();
        compteRepository.deleteById(saved.getCode());
        assertThat(compteRepository.count()).isEqualTo(countBefore - 1);
    }
}
