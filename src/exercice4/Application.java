package exercice4;

public class Application {
    public static void main(String[] args) {
        Employe ingenieur = new Ingenieur("Bennani", "Youssef", "y.bennani@entreprise.ma", "0611111111", 15000, "Big Data");
        Employe manager = new Manager("El Idrissi", "Khadija", "k.elidrissi@entreprise.ma", "0622222222", 20000, "Développement");

        System.out.println("=== Exercice 4 : Salaires ===");
        System.out.println(ingenieur);
        System.out.println(manager);
    }
}
