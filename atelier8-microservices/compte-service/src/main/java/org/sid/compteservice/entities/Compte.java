package org.sid.compteservice.entities;

import java.time.LocalDate;

import org.sid.compteservice.enums.TypeCompte;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Atelier 8 : entite persistante Compte.
 *
 * Remarque : l'enonce declare dateCreation en java.util.Date. On utilise
 * LocalDate, l'API date moderne de Java 17, mappee nativement par JPA 3.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;
    private double solde;
    private LocalDate dateCreation;

    @Enumerated(EnumType.STRING)
    private TypeCompte type;
}
