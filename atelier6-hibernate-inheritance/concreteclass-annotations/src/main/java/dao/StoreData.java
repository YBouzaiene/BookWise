package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import domaine.Contract_Employee;
import domaine.Employee;
import domaine.Regular_Employee;

/**
 * Atelier 6 - table par classe concrete : insere les deux types concrets.
 *
 * Un "Employee" nu n'a pas de table propre dans cette strategie (la classe
 * mere est abstraite), on n'insere donc que des Regular_Employee et des
 * Contract_Employee.
 *
 * La relecture "from Employee" montre que Hibernate interroge l'union des
 * deux tables concretes (UNION ALL) pour reconstituer la hierarchie.
 */
public class StoreData {

    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction t = session.beginTransaction();

        Regular_Employee e1 = new Regular_Employee();
        e1.setName("Nour");
        e1.setSalary(45000);
        e1.setBonus(6);

        Contract_Employee e2 = new Contract_Employee();
        e2.setName("Yassine");
        e2.setPay_per_hour(900);
        e2.setContract_duration("18 hours");

        session.persist(e1);
        session.persist(e2);

        t.commit();
        session.close();

        System.out.println("First employee Created Successfully" + e1.toString());
        System.out.println("Second employee Created Successfully" + e2.toString());

        readBack(factory);
        factory.close();
    }

    private static void readBack(SessionFactory factory) {
        Session session = factory.openSession();
        System.out.println("---- Relecture (union des tables concretes) ----");
        session.createQuery("from Employee", Employee.class).list().forEach(e ->
                System.out.println("  id=" + e.getId()
                        + " | type=" + e.getClass().getSimpleName()
                        + " | nom=" + e.getName()));
        session.close();
    }
}
