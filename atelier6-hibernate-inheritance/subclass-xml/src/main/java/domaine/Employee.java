package domaine;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Classe mere - version XML (strategie table par sous-classe).
 * Mappage dans domaine/employee.hbm.xml.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private int id;
    private String name;
}
