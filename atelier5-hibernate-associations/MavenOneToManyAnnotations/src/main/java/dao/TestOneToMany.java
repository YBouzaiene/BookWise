package dao;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import domaine.Account;
import domaine.Employee;

/**
 * Atelier 5 (mappage annotations) : meme scenario que la variante XML.
 *
 * Difference essentielle demandee par l'enonce : chaque Account recoit
 * explicitement son Employee (a1.setEmployee(employee)), car c'est le cote
 * ManyToOne qui possede la colonne de cle etrangere.
 */
public class TestOneToMany {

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

        // Bidirectionnel
        Employee employee = new Employee();
        employee.setEmail("demo-user-first@mail.com");
        employee.setFirst_name("demo-one");
        employee.setLast_name("user-one");

        Account a1 = new Account();
        a1.setAcc_number("Account detail 1");
        a1.setEmployee(employee);
        Account a2 = new Account();
        a2.setAcc_number("Account detail 2");
        a2.setEmployee(employee);

        Set<Account> accountList = new HashSet<Account>();
        accountList.add(a1);
        accountList.add(a2);

        employee.setAccounts(accountList);

        session.save(employee);
        session.save(a1);
        session.save(a2);

        t.commit(); // transaction is commited
        session.close();

        System.out.println("Employee Created Successfully" + employee.toString());

        // Verification : relecture de l'employe et de ses comptes.
        readBack(factory, employee.getEmployeeId());

        factory.close();
    }

    /** Relit l'employe par son id et affiche la liste de ses comptes. */
    private static void readBack(SessionFactory factory, Integer employeeId) {
        Session session = factory.openSession();
        Employee found = session.get(Employee.class, employeeId);

        System.out.println("---- Relecture depuis la base ----");
        System.out.println("Employee id = " + found.getEmployeeId()
                + ", nom = " + found.getFirst_name() + " " + found.getLast_name());
        System.out.println("Nombre de comptes = " + found.getAccounts().size());
        for (Account acc : found.getAccounts()) {
            System.out.println("  compte " + acc.getAccountId() + " -> " + acc.getAcc_number());
        }
        session.close();
    }
}
