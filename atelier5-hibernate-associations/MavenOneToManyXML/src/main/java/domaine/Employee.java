package domaine;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Employe. POJO mappe par domaine/Employee.hbm.xml (aucune annotation JPA ici).
 * Un employe possede 1..* comptes.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private Integer employeeId;
    private String first_name;
    private String last_name;
    private String email;

    /** Association OneToMany, mappee par l'element <set> de Employee.hbm.xml. */
    private Set<Account> accounts;
}
