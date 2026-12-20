package exercice7;

public class CarteCredit extends Paiement {
    private String numeroCarte;
    private String titulaire;

    public CarteCredit(String numeroCarte, String titulaire) {
        super();
        this.numeroCarte = numeroCarte;
        this.titulaire = titulaire;
    }

    @Override
    public void effectuerPaiement(double montant) {
        this.montant = montant;
        String fin = numeroCarte.substring(numeroCarte.length() - 4);
        System.out.println("[" + numeroTransaction + "] Paiement de " + montant
                + " DH par carte de crédit (**** **** **** " + fin + ", " + titulaire + ") : accepté.");
    }
}
