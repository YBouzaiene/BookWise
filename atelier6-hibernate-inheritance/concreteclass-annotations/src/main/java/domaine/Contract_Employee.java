package domaine;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Table concrete "contract_employee" : id, name, pay_per_hour, contract_duration. */
@Entity
@Table(name = "contract_employee")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Contract_Employee extends Employee {

    private float pay_per_hour;
    private String contract_duration;
}
