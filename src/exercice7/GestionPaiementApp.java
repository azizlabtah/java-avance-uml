package exercice7;

public class GestionPaiementApp {
    public static void main(String[] args) {
        Commande[] commandes = {
                new Commande("CMD-001", 1250.00, new CarteCredit("4111111111111111", "Hamza Tazi")),
                new Commande("CMD-002", 349.90, new PayPal("hamza.tazi@gmail.com")),
                new Commande("CMD-003", 89.50, new CarteCredit("5500000000000004", "Nadia Berrada"))
        };

        System.out.println("=== Exercice 7 : Polymorphisme ===");
        for (Commande c : commandes) {
            c.processPayment();
        }
    }
}
