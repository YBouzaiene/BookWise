package domaine;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Employe permanent (strategie joined).
 * idregular n'est PAS un attribut : il est porte par &lt;key&gt; dans le hbm.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Regular_Employee extends Employee {

    private float salary;
    private int bonus;
}
