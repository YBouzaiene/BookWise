package aspects;

import metier.CustomerAccount;

public aspect log3 {
    pointcut logOperation(CustomerAccount c)
        : execution(* metier.CustomerAccount.retirer(..)) && target(c);

    Object around(CustomerAccount c) : logOperation(c) {
        System.out.println("=> Entree dans la methode retirer, solde avant = " + c.getSolde());
        Object ret = proceed(c);
        System.out.println("<= Sortie de la methode retirer, solde apres = " + c.getSolde());
        return ret;
    }
}