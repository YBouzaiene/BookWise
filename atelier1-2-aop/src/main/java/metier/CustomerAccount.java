package metier;

public class CustomerAccount {
    private double solde;
    private int code;

    public CustomerAccount(int code) { this.solde = 0.0; this.code = code; }
    public CustomerAccount(int code, double solde) { this.solde = solde; this.code = code; }

    public void retirer(double montant) { this.solde -= montant; }
    public void deposer(double montant) { this.solde += montant; }
    public double getSolde() { return solde; }
    public int getCode() { return code; }

    @Override
    public String toString() { return "CustomerAccount [solde=" + solde + ", code=" + code + "]"; }
}