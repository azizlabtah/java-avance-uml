package exercice7;

public class PayPal extends Paiement {
    private String email;

    public PayPal(String email) {
        super();
        this.email = email;
    }

    @Override
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        System.out.println("[" + numeroTransaction + "] Paiement de " + montant
                + " DH via PayPal (compte " + email + ") : accepté.");
    }
}
