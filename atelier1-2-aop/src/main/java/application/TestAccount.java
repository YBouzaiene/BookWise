package application;

import metier.CustomerAccount;

public class TestAccount {
    public static void main(String[] args) {
        CustomerAccount c = new CustomerAccount(1, 2000.0);
        c.retirer(1050.0);
        c.deposer(200.0);
        try {
            c.retirer(99999.0);
        } catch (RuntimeException e) {
            System.out.println("EXCEPTION : " + e.getMessage());
        }
        System.out.println(c);
    }
}