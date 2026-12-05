package demo.simple;

/**
 * Atelier 7 - proprietes simples : classe executable de demonstration.
 * Affiche l'etat du bean avant/apres modification des deux proprietes.
 */
public class TestMyBean {

    public static void main(String[] args) {
        MyBean bean = new MyBean();

        System.out.println("--- etat initial (valeurs par defaut) ---");
        System.out.println("strProperty = " + bean.getStrProperty());
        System.out.println("flg         = " + bean.isFlg());

        bean.setStrProperty("BookWise");
        bean.setFlg(true);

        System.out.println("--- apres modification ---");
        System.out.println("strProperty = " + bean.getStrProperty());
        System.out.println("flg         = " + bean.isFlg());
    }
}
