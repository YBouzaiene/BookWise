package domaine;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Employe sous contrat (strategie joined).
 * idcontract n'est PAS un attribut : il est porte par &lt;key&gt; dans le hbm.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Contract_Employee extends Employee {

    private float pay_per_hour;
    private String contract_duration;
}
