package beans.compteur;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;

/**
 * Atelier 7 - exercice 1 : CompteurBean.
 *
 * Proprietes : int valeur, String nom.
 * La propriete "valeur" est LIEe : tout afficheur abonne (listener) est
 * notifie a chaque changement. Le bean offre incrementer() / decrementer().
 */
public class CompteurBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private int valeur;
    private String nom;

    private final PropertyChangeSupport changeSupport = new PropertyChangeSupport(this);

    public CompteurBean() {
        this(0, "Compteur");
    }

    public CompteurBean(int valeur, String nom) {
        this.valeur = valeur;
        this.nom = nom;
    }

    /** Incrementation : la valeur liee est notifiee aux ecouteurs. */
    public synchronized void incrementer() {
        int old = valeur;
        valeur = valeur + 1;
        changeSupport.firePropertyChange("valeur", old, valeur);
    }

    /** Decrementation : la valeur liee est notifiee aux ecouteurs. */
    public synchronized void decrementer() {
        int old = valeur;
        valeur = valeur - 1;
        changeSupport.firePropertyChange("valeur", old, valeur);
    }

    public synchronized int getValeur() {
        return valeur;
    }

    public synchronized void setValeur(int valeur) {
        int old = this.valeur;
        this.valeur = valeur;
        changeSupport.firePropertyChange("valeur", old, valeur);
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public synchronized void addPropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    public synchronized void removePropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.removePropertyChangeListener(listener);
    }
}
