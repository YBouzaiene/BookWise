package domaine;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Employe permanent : salaire fixe + bonus. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Regular_Employee extends Employee {

    private float salary;
    private int bonus;
}
