package beans;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;

/**
 * Atelier 7 - proprietes liees AVEC CONTRAINTES (constrained properties).
 *
 * Correspond au second "MonBean" de l'enonce (celui qui combine
 * PropertyChangeSupport et VetoableChangeSupport). Il est renomme
 * MonBeanContraint pour cohabiter avec le bean a proprietes simplement liees.
 *
 * Principe : avant d'accepter la nouvelle valeur, on demande l'avis des
 * VetoableChangeListener. Si l'un d'eux leve une PropertyVetoException,
 * le changement est annule et l'ancienne valeur est restauree.
 */
public class MonBeanContraint implements Serializable {

    private static final long serialVersionUID = 1L;

    protected int oldValeur;
    protected int valeur;

    PropertyChangeSupport changeSupport;
    VetoableChangeSupport vetoableSupport;

    public MonBeanContraint() {
        valeur = 0;
        oldValeur = 0;

        changeSupport = new PropertyChangeSupport(this);
        vetoableSupport = new VetoableChangeSupport(this);
    }

    public synchronized void setValeur(int val) {
        oldValeur = valeur;
        valeur = val;

        // 1) Phase de veto : si un ecouteur refuse, on revient en arriere.
        try {
            vetoableSupport.fireVetoableChange("valeur", Integer.valueOf(oldValeur),
                    Integer.valueOf(valeur));
        } catch (PropertyVetoException e) {
            System.out.println("MonBean, un veto est emis :  " + e.getMessage());
            valeur = oldValeur;
        }

        // 2) Phase de notification : seulement si la valeur a effectivement change.
        if (valeur != oldValeur) {
            changeSupport.firePropertyChange("valeur", oldValeur, valeur);
        }
    }

    public synchronized int getValeur() {
        return valeur;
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
