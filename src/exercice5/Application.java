package exercice5;

public class Application {
    public static void main(String[] args) {
        Figure[] figures = {
                new Cercle("Cercle", 3),
                new Rectangle("Rectangle", 5, 2),
                new Triangle("Triangle", 3, 4, 5)
        };

        System.out.println("=== Exercice 5 : Figures géométriques ===");
        for (Figure f : figures) {
            f.afficherDetails();
        }
    }
}
