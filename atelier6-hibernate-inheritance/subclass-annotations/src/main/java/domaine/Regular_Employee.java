package domaine;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** La colonne IDREGULAR est la cle etrangere vers employee(id). */
@Entity
@Table(name = "regular_employee")
@PrimaryKeyJoinColumn(name = "IDREGULAR")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Regular_Employee extends Employee {

    private float salary;
    private int bonus;
}
