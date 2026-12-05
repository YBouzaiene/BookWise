package beans;

import java.beans.BeanDescriptor;
import java.beans.BeanInfo;
import java.beans.EventSetDescriptor;
import java.beans.Introspector;
import java.beans.MethodDescriptor;
import java.beans.PropertyDescriptor;

/**
 * Atelier 7 - introspection d'un JavaBean.
 *
 * L'introspection permet de decouvrir dynamiquement les proprietes,
 * methodes et evenements d'un bean, sans connaitre son code source.
 */
public class TestIntrospection {

    public static void main(String[] args) throws Exception {
        BeanInfo bi = Introspector.getBeanInfo(MonBean.class);
        BeanDescriptor unBeanDescriptor = bi.getBeanDescriptor();
        System.out.println("Nom du bean : " + unBeanDescriptor.getName());
        System.out.println("Classe du bean : " + unBeanDescriptor.getBeanClass());

        // ******************** 1 ere methode *************************
        System.out.println("1ere methode (proprietes)");
        PropertyDescriptor[] propertyDescriptor = bi.getPropertyDescriptors();
        for (int i = 0; i < propertyDescriptor.length; i++) {
            System.out.println(" Nom propriete    : " + propertyDescriptor[i].getName());
            System.out.println(" Type propriete   : " + propertyDescriptor[i].getPropertyType());
            System.out.println(" Getter propriete : " + propertyDescriptor[i].getReadMethod());
            System.out.println(" Setter propriete : " + propertyDescriptor[i].getWriteMethod());
        }

        // ******************** 2 eme methode *************************
        System.out.println("2eme methode (methodes)");
        MethodDescriptor[] methodDescriptor = bi.getMethodDescriptors();
        for (int i = 0; i < methodDescriptor.length; i++) {
            System.out.println(" Methode : " + methodDescriptor[i].getName());
        }

        // ******************** 3 eme methode *************************
        System.out.println("3eme methode (evenements)");
        EventSetDescriptor[] unEventSetDescriptor = bi.getEventSetDescriptors();
        for (int i = 0; i < unEventSetDescriptor.length; i++) {
            System.out.println(" Nom evt             : " + unEventSetDescriptor[i].getName());
            System.out.println(" Methode add evt     : " + unEventSetDescriptor[i].getAddListenerMethod());
            System.out.println(" Methode remove evt  : " + unEventSetDescriptor[i].getRemoveListenerMethod());
            methodDescriptor = unEventSetDescriptor[i].getListenerMethodDescriptors();
            for (int j = 0; j < methodDescriptor.length; j++) {
                System.out.println(" Event Type: " + methodDescriptor[j].getName());
            }
        }
    }
}
