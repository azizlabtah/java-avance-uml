package exercice3;

public class Application {
    public static void main(String[] args) {
        Vehicule[] vehicules = {
                new Vehicule("Véhicule générique", 10000),
                new Voiture("Clio", 180000, "Clio 5", 2023),
                new Moto("MT-07", 95000, "Yamaha", 73),
                new Avion("A320", 900000000, "Royal Air Maroc", 871)
        };

        System.out.println("=== Exercice 3 : Véhicules ===");
        for (Vehicule v : vehicules) {
            v.emettreSon();
            v.afficherInformations();
            System.out.println();
        }
    }
}
