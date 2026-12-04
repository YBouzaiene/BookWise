package aspects;

import metier.CustomerAccount;

public aspect PatchAspect {
    pointcut patch(CustomerAccount c, double mt)
        : call(* metier..CustomerAccount.retirer(..)) && args(mt) && target(c);

    void around(CustomerAccount c, double mt) : patch(c, mt) {
        if (mt <= c.getSolde()) {
            proceed(c, mt);
        } else {
            throw new RuntimeException("Solde insuffisant [mt=" + mt + ", Solde =" + c.getSolde() + "]");
        }
    }
}