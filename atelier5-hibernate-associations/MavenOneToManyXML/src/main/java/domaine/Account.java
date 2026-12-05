package domaine;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Compte bancaire. POJO mappe par domaine/Account.hbm.xml.
 * Chaque compte appartient a un et un seul employe.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {
    private Integer accountId;
    private String acc_number;

    /** Association ManyToOne, mappee par l'element <many-to-one> de Account.hbm.xml. */
    private Employee employee;
}
