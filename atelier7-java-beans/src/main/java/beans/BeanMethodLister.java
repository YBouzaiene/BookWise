package beans;

import java.lang.reflect.Method;

/**
 * Atelier 7 - exercice 3.
 *
 * Methode prenant le nom (simple) d'un bean et affichant toutes ses methodes,
 * obtenues par introspection (getMethodDescriptors) apres chargement de la
 * classe par reflexion.
 */
public class BeanMethodLister {

    /**
     * @param beanSimpleName nom de classe du bean, par exemple "MonBean"
     *                       ou "beans.compteur.CompteurBean"
     */
    public static void afficherMethodes(String beanSimpleName) {
        // Completion du nom : si l'utilisateur ne donne que la classe,
        // on tente les packages des beans de l'atelier.
        String[] candidats = {
                beanSimpleName,
                "beans." + beanSimpleName,
                "demo.simple." + beanSimpleName,
                "beans.compteur." + beanSimpleName
        };

        for (String candidat : candidats) {
            try {
                Class<?> clazz = Class.forName(candidat);
                System.out.println("Methodes du bean " + clazz.getName() + " :");
                for (Method m : clazz.getDeclaredMethods()) {
                    System.out.println("  " + m);
                }
                return;
            } catch (ClassNotFoundException e) {
                // on essaie le candidat suivant
            }
        }
        System.out.println("Bean introuvable : " + beanSimpleName);
    }

    public static void main(String[] args) {
        afficherMethodes("MonBean");
        afficherMethodes("CompteurBean");
    }
}
