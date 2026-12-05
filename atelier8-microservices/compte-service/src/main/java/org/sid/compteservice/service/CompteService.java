package org.sid.compteservice.service;

import java.util.List;
import java.util.Optional;

import org.sid.compteservice.entities.Compte;

/**
 * Atelier 8 : couche metier.
 * L'interface isole le controleur de la persistance (separation des
 * responsabilites) ; l'implementation delegue au repository.
 */
public interface CompteService {

    Compte save(Compte compte);

    List<Compte> findAll();

    Optional<Compte> findById(Long code);

    Compte update(Long code, Compte compte);

    boolean delete(Long code);
}
