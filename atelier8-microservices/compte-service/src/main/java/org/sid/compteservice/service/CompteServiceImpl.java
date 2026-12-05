package org.sid.compteservice.service;

import java.util.List;
import java.util.Optional;

import org.sid.compteservice.entities.Compte;
import org.sid.compteservice.repositories.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Atelier 8 : implementation de la couche metier.
 */
@Service
@Transactional
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;

    public CompteServiceImpl(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @Override
    public Compte save(Compte compte) {
        return compteRepository.save(compte);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Compte> findAll() {
        return compteRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Compte> findById(Long code) {
        return compteRepository.findById(code);
    }

    /**
     * Mise a jour : on recharge l'entite existante et on remplace ses champs,
     * afin de conserver le meme identifiant.
     */
    @Override
    public Compte update(Long code, Compte compte) {
        return compteRepository.findById(code)
                .map(existing -> {
                    existing.setSolde(compte.getSolde());
                    existing.setDateCreation(compte.getDateCreation());
                    existing.setType(compte.getType());
                    return compteRepository.save(existing);
                })
                .orElseThrow(() -> new java.util.NoSuchElementException("Compte introuvable : " + code));
    }

    @Override
    public boolean delete(Long code) {
        if (!compteRepository.existsById(code)) {
            return false;
        }
        compteRepository.deleteById(code);
        return true;
    }
}
