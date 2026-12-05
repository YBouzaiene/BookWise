package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import domaine.Contract_Employee;
import domaine.Employee;
import domaine.Regular_Employee;

/**
 * Atelier 6 - table par hierarchie (annotations) : meme code que la variante XML.
 * Les employes sont differents pour ne pas confondre avec les lignes deja inserees.
 */
public class StoreData {

    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction t = session.beginTransaction();

        Employee e1 = new Employee();
        e1.setName("Ali");

        Regular_Employee e2 = new Regular_Employee();
        e2.setName("Mohamed");
        e2.setSalary(42000);
        e2.setBonus(7);

        Contract_Employee e3 = new Contract_Employee();
        e3.setName("Sarah");
        e3.setPay_per_hour(850);
        e3.setContract_duration("12 hours");

        session.persist(e1);
        session.persist(e2);
        session.persist(e3);

        t.commit();
        session.close();

        System.out.println("First employee Created Successfully" + e1.toString());
        System.out.println("Second employee Created Successfully" + e2.toString());
        System.out.println("Third employee Created Successfully" + e3.toString());

        readBack(factory);
        factory.close();
    }

    private static void readBack(SessionFactory factory) {
        Session session = factory.openSession();
        System.out.println("---- Relecture depuis la table employee ----");
        session.createQuery("from Employee", Employee.class).list().forEach(e ->
                System.out.println("  id=" + e.getId()
                        + " | type=" + e.getClass().getSimpleName()
                        + " | nom=" + e.getName()));
        session.close();
    }
}
