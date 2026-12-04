package aspects;

public aspect log {
    pointcut logOperation()
        : call(void metier.CustomerAccount.retirer(double))
       || call(void metier.CustomerAccount.deposer(double));

    before() : logOperation() {
        System.out.println("AVANT l'operation (retrait/depot)");
    }
    after() : logOperation() {
        System.out.println("APRES l'operation (retrait/depot)");
    }
}