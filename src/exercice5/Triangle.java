package exercice5;

/** Triangle défini par ses trois côtés (aire calculée avec la formule de Héron). */
public class Triangle extends Figure {
    private double a;
    private double b;
    private double c;

    public Triangle(String nom, double a, double b, double c) {
        super(nom);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double calculerAire() {
        double p = calculerPerimetre() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double calculerPerimetre() {
        return a + b + c;
    }
}
