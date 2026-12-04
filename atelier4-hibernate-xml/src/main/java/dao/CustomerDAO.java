package dao;

import java.util.List;
import java.util.function.Consumer;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import domaine.Customer;

public class CustomerDAO implements AutoCloseable {
    private final SessionFactory factory;

    public CustomerDAO() {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        this.factory = cfg.buildSessionFactory();
    }

    private void inTx(Consumer<Session> work) {
        Transaction t = null;
        try (Session s = factory.openSession()) {
            t = s.beginTransaction();
            work.accept(s);
            t.commit();
        } catch (RuntimeException e) {
            if (t != null && t.isActive()) t.rollback();
            throw e;
        }
    }

    // C
    public void create(Customer c) { inTx(s -> s.persist(c)); }

    // R : par id
    public Customer findById(int id) {
        try (Session s = factory.openSession()) { return s.get(Customer.class, id); }
    }

    // R : tous
    public List<Customer> findAll() {
        try (Session s = factory.openSession()) {
            return s.createQuery("from Customer", Customer.class).list();
        }
    }

    // U
    public void update(Customer c) { inTx(s -> s.update(c)); }

    // D
    public void delete(int id) {
        inTx(s -> {
            Customer c = s.get(Customer.class, id);
            if (c != null) s.delete(c);
        });
    }

    @Override
    public void close() { factory.close(); }
}