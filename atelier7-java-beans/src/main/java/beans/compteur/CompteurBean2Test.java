package beans.compteur;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

/**
 * Atelier 7 - exercice 2 : test du CompteurBean2.
 *
 * Le compteur est borne a [0, 2]. Le listener de veto refuse toute valeur
 * hors de cet intervalle ; les increments au-dela de 2 sont donc rejetes.
 */
public class CompteurBean2Test {

    public static void main(String[] args) {
        CompteurBean2 compteur = new CompteurBean2(0, "CompteurBorne", 0, 2);

        compteur.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent event) {
                System.out.println("[AFFICHEUR] " + event.getNewValue());
            }
        });

        compteur.addVetoableChangeListener(new VetoableChangeListener() {
            @Override
            public void vetoableChange(PropertyChangeEvent event) throws PropertyVetoException {
                int nouvelle = ((Integer) event.getNewValue()).intValue();
                if (nouvelle < compteur.getMin() || nouvelle > compteur.getMax()) {
                    throw new PropertyVetoException(
                            "valeur " + nouvelle + " hors bornes [" + compteur.getMin()
                                    + ", " + compteur.getMax() + "]", event);
                }
            }
        });

        System.out.println("Incrementation x4 (limite max = 2) :");
        compteur.incrementer();
        compteur.incrementer();
        compteur.incrementer();
        compteur.incrementer();

        System.out.println("Valeur finale = " + compteur.getValeur());
    }
}
