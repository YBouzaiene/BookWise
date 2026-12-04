package aspects;

import metier.CustomerAccount;

public aspect PatchAspect2 {
    pointcut patch2(double mt) : call(* metier..CustomerAccount.retirer(..)) && args(mt);

    void around(double mt) : patch2(mt) {
        CustomerAccount cp = (CustomerAccount) thisJoinPoint.getTarget();
        if (mt <= cp.getSolde()) {
            proceed(mt);
        } else {
            throw new RuntimeException("Solde insuffisant (args seul) [mt=" + mt + ", Solde =" + cp.getSolde() + "]");
        }
    }
}