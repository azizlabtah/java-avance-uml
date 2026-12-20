package exercice1;

public class Application {
    public static void main(String[] args) {
        Adherent adherent = new Adherent("Alaoui", "Sara", "sara.alaoui@gmail.com", "0612345678", 22, 101);

        Auteur auteur = new Auteur("Hugo", "Victor", "victor.hugo@mail.fr", "0600000000", 83, 7);
        Livre livre = new Livre(123456, "Les Misérables", auteur);

        System.out.println("=== Exercice 1 : Bibliothèque ===");
        System.out.println(adherent);
        System.out.println(livre);
    }
}
