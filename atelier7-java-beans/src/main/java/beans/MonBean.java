package beans;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;

/**
 * Atelier 7 - proprietes liees (bound properties).
 *
 * Une propriete liee notifie ses ecouteurs a chaque changement de valeur.
 * On s'appuie sur PropertyChangeSupport, qui gere la liste des ecouteurs
 * et diffuse les evenements PropertyChangeEvent.
 */
public class MonBean implements Serializable {

    private static final long serialVersionUID = 1L;

    protected int valeur;

    /** Objet utilitaire fourni par java.beans pour la diffusion d'evenements. */
    PropertyChangeSupport changeSupport;

    public MonBean() {
        valeur = 0;

        changeSupport = new PropertyChangeSupport(this);
    }

    /**
     * Mutateur de la propriete liee : on memorise l'ancienne valeur,
     * on affecte la nouvelle, puis on notifie les ecouteurs.
     */
    public synchronized void setValeur(int val) {
        int oldValeur = valeur;
        valeur = val;

        changeSupport.firePropertyChange("valeur", oldValeur, valeur);
    }

    public synchronized int getValeur() {
        return valeur;
    }

    /**
     * Abonnement d'un ecouteur : le nom de la methode suit la convention
     * JavaBeans addXxxListener.
     */
    public synchronized void addPropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    public synchronized void removePropertyChangeListener(PropertyChangeListener listener) {
        changeSupport.removePropertyChangeListener(listener);
    }
}
