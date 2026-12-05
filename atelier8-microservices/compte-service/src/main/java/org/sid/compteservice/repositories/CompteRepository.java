package org.sid.compteservice.repositories;

import org.sid.compteservice.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Atelier 8 : couche DAO.
 * JpaRepository fournit deja l'implementation de toutes les methodes CRUD
 * (save, findAll, findById, deleteById, ...).
 */
public interface CompteRepository extends JpaRepository<Compte, Long> {
}
