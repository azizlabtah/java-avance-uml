package exercice6;

public class GestionBibliothequeApp {
    public static void main(String[] args) {
        Livre livre1 = new Livre("L'Alchimiste", "Paulo Coelho");
        Livre livre2 = new Livre("Clean Code", "Robert C. Martin");
        DVD dvd1 = new DVD("Inception", "Christopher Nolan");
        DVD dvd2 = new DVD("Interstellar", "Christopher Nolan");

        Utilisateur amine = new Utilisateur("Amine");
        Utilisateur salma = new Utilisateur("Salma");

        System.out.println("=== Exercice 6 : Interfaces ===");
        amine.emprunterObjet(livre1);
        amine.emprunterObjet(dvd1);
        salma.emprunterObjet(livre2);
        salma.emprunterObjet(dvd1);   // déjà emprunté par Amine
        salma.emprunterObjet(dvd2);

        System.out.println("--- Retours ---");
        dvd1.retourner();
        livre1.retourner();
        livre1.retourner();           // déjà retourné

        salma.emprunterObjet(dvd1);   // de nouveau disponible
    }
}
