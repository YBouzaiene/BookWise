package beans;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

/**
 * Atelier 7 - demonstration des proprietes liees avec contraintes.
 *
 * L'ecouteur de veto refuse toute valeur superieure a 100 : la valeur 200
 * est donc rejetee et le bean conserve 10.
 */
public class TestMonBeanContraint {

    public static void main(String[] args) {
        new TestMonBeanContraint();
    }

    public TestMonBeanContraint() {
        MonBeanContraint monBean = new MonBeanContraint();

        monBean.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent event) {
                System.out.println("propertyChange : valeur = " + event.getNewValue());
            }
        });

        monBean.addVetoableChangeListener(new VetoableChangeListener() {
            @Override
            public void vetoableChange(PropertyChangeEvent event) throws PropertyVetoException {
                System.out.println("vetoableChange : valeur = " + event.getNewValue());
                if (((Integer) event.getNewValue()).intValue() > 100) {
                    throw new PropertyVetoException("valeur superieure a 100", event);
                }
            }
        });

        System.out.println("valeur = " + monBean.getValeur());
        monBean.setValeur(10);
        System.out.println("valeur = " + monBean.getValeur());
        monBean.setValeur(200);
        System.out.println("valeur = " + monBean.getValeur());
    }
}
