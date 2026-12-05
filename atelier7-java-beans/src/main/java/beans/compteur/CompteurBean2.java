package beans.compteur;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;

/**
 * Atelier 7 - exercice 2 : CompteurBean2.
 *
 * Version avec CONTRAINTES : l'incrementation et la decrementation sont
 * bornees par [min, max]. Un VetoableChangeListener peut refuser le
 * depassement de la limite ; le compteur reste alors inchange.
 */
public class CompteurBean2 implements Serializable {

    private static final long serialVersionUID = 1L;

    private int valeur;
    private String nom;
    private final int min;
    private final int max;

    private final PropertyChangeSupport changeSupport = new PropertyChangeSupport(this);
    private final VetoableChangeSupport vetoableSupport = new VetoableChangeSupport(this);

    public CompteurBean2(int valeur, String nom, int min, int max) {
        this.valeur = valeur;
        this.nom = nom;
        this.min = min;
        this.max = max;
    }

    public synchronized void incrementer() {
        changerValeur(valeur + 1);
    }

    public synchronized void decrementer() {
        changerValeur(valeur - 1);
    }

    /**
     * Applique un changement de valeur en deux phases :
     *   1. veto des ecouteurs (contrainte)
     *   2. notification des ecouteurs (propriete liee) si accepte
     */
    private void changerValeur(int nouvelle) {
        int old = valeur;
        try {
            vetoableSupport.fireVetoableChange("valeur", Integer.valueOf(old), Integer.valueOf(nouvelle));
        } catch (PropertyVetoException e) {
            System.out.println("[VETO] " + e.getMessage());
            return; // la valeur reste inchangee
        }
        valeur = nouvelle;
        changeSupport.firePropertyChange("valeur", old, valeur);
    }

    public synchronized int getValeur() {
        return valeur;
    }

    public String getNom() {
        return nom;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public synchronized void addPropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    public synchronized void removePropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.removePropertyChangeListener(listener);
    }

    public synchronized void addVetoableChangeListener(VetoableChangeListener listener) {
        vetoableSupport.addVetoableChangeListener(listener);
    }

    public synchronized void removeVetoableChangeListener(VetoableChangeListener listener) {
        vetoableSupport.removeVetoableChangeListener(listener);
    }
}
