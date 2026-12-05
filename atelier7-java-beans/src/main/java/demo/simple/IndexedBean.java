package demo.simple;

/**
 * Atelier 7 - proprietes indexees.
 *
 * Une propriete indexee expose un tableau selon deux paires d'accesseurs :
 *   - getElements() / setElements(String[])       : tableau complet
 *   - getElements(int) / setElements(int, String) : un element a la position donnee
 */
public class IndexedBean {

    private String[] elements;

    /** Getter du tableau complet. */
    public String[] getElements() {
        return elements;
    }

    /** Setter du tableau complet. */
    public void setElements(String[] elements) {
        this.elements = elements;
    }

    /** Getter indexe : retourne l'element a la position index. */
    public String getElements(int index) {
        return elements[index];
    }

    /** Setter indexe : remplace l'element a la position index. */
    public void setElements(int index, String elements) {
        this.elements[index] = elements;
    }
}
