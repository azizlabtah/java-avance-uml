package exercice7;

public abstract class Paiement {
    private static int compteur = 0;

    protected String numeroTransaction;
    protected double montant;

    public Paiement() {
        compteur++;
        this.numeroTransaction = String.format("TX-%04d", compteur);
    }

    public abstract void effectuerPaiement(double montant);

    public String getNumeroTransaction() { return numeroTransaction; }
    public double getMontant() { return montant; }
}
