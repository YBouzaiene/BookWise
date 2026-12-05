package beans.compteur;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/**
 * Atelier 7 - exercice 1 : test du CompteurBean.
 *
 * L'"afficheur" est ici un PropertyChangeListener qui met a jour son
 * affichage a chaque changement de "valeur".
 */
public class CompteurBeanTest {

    public static void main(String[] args) {
        CompteurBean compteur = new CompteurBean(0, "MonCompteur");

        // L'afficheur : simple listener qui recoit les nouvelles valeurs.
        compteur.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent event) {
                System.out.println("[AFFICHEUR] " + event.getNewValue());
            }
        });

        System.out.println("Incrementation x3 :");
        compteur.incrementer();
        compteur.incrementer();
        compteur.incrementer();

        System.out.println("Decrementation x1 :");
        compteur.decrementer();

        System.out.println("Valeur finale de " + compteur.getNom() + " = " + compteur.getValeur());
    }
}
