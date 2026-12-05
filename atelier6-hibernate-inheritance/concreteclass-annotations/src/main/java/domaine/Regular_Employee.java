package domaine;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Table concrete "regular_employee" : id, name, salary, bonus. */
@Entity
@Table(name = "regular_employee")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Regular_Employee extends Employee {

    private float salary;
    private int bonus;
}
