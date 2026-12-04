package jdbcDemo;

import Logique.Employee;
import Logique.EmployeeDAO;
import java.sql.SQLException;

/**
 * Main console de l'atelier 3 (2-tiers : cette classe = tiers client,
 * MySQL = tiers serveur). Execute des operations CRUD de demonstration.
 */
public class Driver {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();
        try {
            System.out.println("=== findAll (initial) ===");
            dao.findAll().forEach(System.out::println);

            Employee e = new Employee(2, "Recreated Demo", 28, "IT");
            dao.delete(2); // rend le test rejouable
            dao.create(e);
            System.out.println("=== apres create(2) ===");
            System.out.println(dao.findById(2));

            e.setEmpDept("Data");
            dao.update(e);
            System.out.println("=== apres update(2) ===");
            System.out.println(dao.findById(2));

            dao.delete(2);
            System.out.println("=== apres delete(2) ===");
            dao.findAll().forEach(System.out::println);
        } catch (SQLException ex) {
            System.err.println("Erreur JDBC : " + ex.getMessage());
            System.err.println("Verifiez que MySQL tourne et que sql/bookwise-init.sql est applique,");
            System.err.println("et que BOOKWISE_DB_URL / BOOKWISE_DB_USER / BOOKWISE_DB_PASSWORD sont corrects.");
            ex.printStackTrace();
        }
    }
}
