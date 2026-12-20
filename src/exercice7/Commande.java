package exercice7;

public class Commande {
    private String reference;
    private double montant;
    private Paiement moyenPaiement;

    public Commande(String reference, double montant, Paiement moyenPaiement) {
        this.reference = reference;
        this.montant = montant;
        this.moyenPaiement = moyenPaiement;
    }

    /** Polymorphisme : la bonne version de effectuerPaiement() est choisie à l'exécution. */
    public void processPayment() {
        System.out.print("Commande " + reference + " -> ");
        moyenPaiement.effectuerPaiement(montant);
    }
}
