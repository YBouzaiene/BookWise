package domaine;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** La colonne IDCONTRACT est la cle etrangere vers employee(id). */
@Entity
@Table(name = "contract_employee")
@PrimaryKeyJoinColumn(name = "IDCONTRACT")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Contract_Employee extends Employee {

    private float pay_per_hour;
    private String contract_duration;
}
