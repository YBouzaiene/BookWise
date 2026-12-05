package org.sid.compteservice.web;

import java.util.List;

import org.sid.compteservice.entities.Compte;
import org.sid.compteservice.service.CompteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Atelier 8 : Rest Controller du micro-service.
 *
 * Endpoints exposes sous /comptes :
 *   POST   /comptes        -> creer un compte
 *   GET    /comptes        -> recuperer tous les comptes
 *   GET    /comptes/{code} -> recuperer un compte par son id
 *   PUT    /comptes/{code} -> mettre a jour un compte
 *   DELETE /comptes/{code} -> supprimer un compte
 */
@RestController
@RequestMapping("/comptes")
public class CompteRestController {

    private final CompteService compteService;

    public CompteRestController(CompteService compteService) {
        this.compteService = compteService;
    }

    /** Creer un compte. */
    @PostMapping
    public ResponseEntity<Compte> save(@RequestBody Compte compte) {
        Compte saved = compteService.save(compte);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /** Recuperer tous les comptes. */
    @GetMapping
    public List<Compte> findAll() {
        return compteService.findAll();
    }

    /** Recuperer un compte par son id. */
    @GetMapping("/{code}")
    public ResponseEntity<Compte> findById(@PathVariable("code") Long code) {
        return compteService.findById(code)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /** Mettre a jour un compte existant. */
    @PutMapping("/{code}")
    public ResponseEntity<Compte> update(@PathVariable("code") Long code, @RequestBody Compte compte) {
        try {
            return ResponseEntity.ok(compteService.update(code, compte));
        } catch (java.util.NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /** Supprimer un compte. */
    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable("code") Long code) {
        if (compteService.delete(code)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
