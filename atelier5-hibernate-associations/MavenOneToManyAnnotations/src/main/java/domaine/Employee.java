package domaine;

import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Employe - version annotations.
 * Aucun fichier .hbm.xml : le mappage est porte par les annotations.
 *
 * mappedBy = "employee" : la relation est pilotee par le champ "employee"
 * de Account (cote ManyToOne), ce qui evite une table de jointure.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "EMPLOYEE")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer employeeId;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private Set<Account> accounts;

    private String first_name;
    private String last_name;
    private String email;
}
