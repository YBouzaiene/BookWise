package dao;

import domaine.Customer;

public class CustomerDAOTest {
    public static void main(String[] args) {
        try (CustomerDAO dao = new CustomerDAO()) {
            dao.delete(1); dao.delete(2);                       // rend le test rejouable

            Customer c1 = new Customer(); c1.setId(1); c1.setNom("customer1");
            Customer c2 = new Customer(); c2.setId(2); c2.setNom("customer2");
            dao.create(c1); dao.create(c2);
            System.out.println("successfully saved");

            System.out.println("--- findAll");
            dao.findAll().forEach(System.out::println);

            System.out.println("--- findById(1) : " + dao.findById(1));

            c2.setNom("customer2-modifie"); dao.update(c2);
            System.out.println("--- apres update : " + dao.findById(2));

            dao.delete(1);
            System.out.println("--- apres delete(1)");
            dao.findAll().forEach(System.out::println);
        }
    }
}