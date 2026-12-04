package aspects;

import metier.CustomerAccount;

public aspect Log2 {
    pointcut logOperation2(CustomerAccount c)
        : (call(void metier.CustomerAccount.retirer(double))
        || call(void metier.CustomerAccount.deposer(double))) && target(c);

    before(CustomerAccount c) : logOperation2(c) {
        System.out.println("********* AVANT l'operation ***********");
        System.out.println(c.toString());
    }
    after(CustomerAccount c) : logOperation2(c) {
        System.out.println("*********** APRES l'operation ***********");
        System.out.println(c.toString());
    }
}