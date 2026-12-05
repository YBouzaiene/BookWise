package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import domaine.Contract_Employee;
import domaine.Employee;
import domaine.Regular_Employee;

/**
 * Atelier 6 - table par hierarchie (XML) : insere un Employee, un
 * Regular_Employee et un Contract_Employee, puis relit la table.
 */
public class StoreData {

    public static void main(String[] args) {
        // creating configuration object
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml"); // populates the data of the configuration file

        // creating session factory object
        SessionFactory factory = cfg.buildSessionFactory();

        // creating session object
        Session session = factory.openSession();

        // creating transaction object
        Transaction t = session.beginTransaction();

        Employee e1 = new Employee();
        e1.setName("Gaurav Chawla");

        Regular_Employee e2 = new Regular_Employee();
        e2.setName("Vivek Kumar");
        e2.setSalary(50000);
        e2.setBonus(5);

        Contract_Employee e3 = new Contract_Employee();
        e3.setName("Arjun Kumar");
        e3.setPay_per_hour(1000);
        e3.setContract_duration("15 hours");

        session.persist(e1);
        session.persist(e2);
        session.persist(e3);

        t.commit(); // transaction is commited
        session.close();

        System.out.println("First employee Created Successfully" + e1.toString());
        System.out.println("Second employee Created Successfully" + e2.toString());
        System.out.println("Third employee Created Successfully" + e3.toString());

        // Verification : la valeur de la colonne discriminatrice "type".
        readBack(factory);

        factory.close();
    }

    /**
     * Relit tous les employes et affiche la classe reelle resolue par Hibernate :
     * c'est la preuve que la colonne "type" est bien interpretee.
     */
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
