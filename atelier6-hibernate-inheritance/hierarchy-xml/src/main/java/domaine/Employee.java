package domaine;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Classe mere de la hierarchie d'employes - version XML.
 * Aucune annotation : tout le mappage est dans domaine/employee.hbm.xml
 * (strategie "table par hierarchie", colonne discriminatrice "type").
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private int id;
    private String name;
}
