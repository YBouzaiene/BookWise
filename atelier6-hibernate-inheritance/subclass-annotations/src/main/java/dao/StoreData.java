package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import domaine.Contract_Employee;
import domaine.Employee;
import domaine.Regular_Employee;

/**
 * Atelier 6 - table par sous-classe (annotations) : meme code, employes differents.
 */
public class StoreData {

    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction t = session.beginTransaction();

        Employee e1 = new Employee();
        e1.setName("Samia");

        Regular_Employee e2 = new Regular_Employee();
        e2.setName("Sami");
        e2.setSalary(61000);
        e2.setBonus(9);

        Contract_Employee e3 = new Contract_Employee();
        e3.setName("Melek");
        e3.setPay_per_hour(1200);
        e3.setContract_duration("30 hours");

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
        System.out.println("---- Relecture (jointure employee <-> sous-classes) ----");
        session.createQuery("from Employee", Employee.class).list().forEach(e ->
                System.out.println("  id=" + e.getId()
                        + " | type=" + e.getClass().getSimpleName()
                        + " | nom=" + e.getName()));
        session.close();
    }
}
