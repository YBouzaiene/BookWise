package demo.simple;

/**
 * Atelier 7 - proprietes indexees : classe executable de demonstration.
 * Illustre les quatre accesseurs (tableau complet + acces par index).
 */
public class TestIndexedBean {

    public static void main(String[] args) {
        IndexedBean bean = new IndexedBean();

        // Setter du tableau complet.
        bean.setElements(new String[] { "UN", "DEUX", "TROIS" });

        System.out.println("--- tableau complet ---");
        for (String s : bean.getElements()) {
            System.out.println("  " + s);
        }

        // Getter indexe.
        System.out.println("element[1] = " + bean.getElements(1));

        // Setter indexe : on remplace un seul element.
        bean.setElements(1, "DEUX-MODIFIE");

        System.out.println("--- apres modification indexee ---");
        for (String s : bean.getElements()) {
            System.out.println("  " + s);
        }
    }
}
