package demo.simple;

/**
 * Atelier 7 - proprietes simples.
 *
 * Un bean respecte les conventions de nommage des accesseurs :
 *   - getXxx() / setXxx(valeur)  pour les proprietes non booleennes
 *   - isXxx()  / setXxx(valeur)  pour les proprietes booleennes
 */
public class MyBean {

    private String strProperty;
    private boolean flg;

    /** Accesseur (getter) standard. */
    public String getStrProperty() {
        return strProperty;
    }

    /** Mutateur (setter) standard. */
    public void setStrProperty(String strProperty) {
        this.strProperty = strProperty;
    }

    /** Pour un booleen, l'accesseur utilise la convention isXxx(). */
    public boolean isFlg() {
        return flg;
    }

    public void setFlg(boolean flg) {
        this.flg = flg;
    }
}
