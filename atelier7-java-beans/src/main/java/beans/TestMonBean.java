package beans;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/**
 * Atelier 7 - demonstration des proprietes liees.
 *
 * On abonne un ecouteur anonyme sur MonBean puis on change la valeur :
 * l'ecouteur est notifie automatiquement (propertyChange).
 */
public class TestMonBean {

    public static void main(String[] args) {
        new TestMonBean();
    }

    public TestMonBean() {
        MonBean monBean = new MonBean();

        monBean.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent event) {
                System.out.println("propertyChange : valeur = " + event.getNewValue());
            }
        });

        System.out.println("valeur = " + monBean.getValeur());
        monBean.setValeur(10);
        System.out.println("valeur = " + monBean.getValeur());
    }
}
