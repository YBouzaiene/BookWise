package domaine;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customer")
@Getter @Setter @NoArgsConstructor
public class Customer {
    @Id
    @Column(name = "id")
    int id;

    @Column(name = "nom")
    String nom;

    @Override
    public String toString() { return id + " " + nom; }
}