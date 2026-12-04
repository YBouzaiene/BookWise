package domaine;

public class Customer {
    int id;
    String nom;

    public Customer() {}
    public Customer(int id, String nom) { this.id = id; this.nom = nom; }

    public int getId() { return this.id; }
    public String getNom() { return this.nom; }
    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }

    @Override
    public String toString() { return id + " " + nom; }
}