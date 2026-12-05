package domaine;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.TableGenerator;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Table par classe concrete - version annotations (3eme strategie).
 *
 * TABLE_PER_CLASS : chaque classe concrete possede sa propre table complete
 * (colonnes heritees + colonnes propres), sans table commune ni jointure.
 * La classe mere reste une @Entity abstraite : elle sert de racine de
 * hierarchie mais n'engendre aucune table a elle seule.
 *
 * Remarque : avec cette strategie, l'identifiant doit etre genere par une
 * sequence/table partagee (pas d'IDENTITY), sinon les id se dupliqueraient
 * entre les deux tables concretes.
 */
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "employee_gen")
    @TableGenerator(name = "employee_gen", table = "id_generator",
            pkColumnName = "gen_name", valueColumnName = "gen_value",
            pkColumnValue = "employee_id", allocationSize = 1)
    private int id;
    private String name;
}
