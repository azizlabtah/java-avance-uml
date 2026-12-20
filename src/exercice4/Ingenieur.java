package exercice4;

public class Ingenieur extends Employe {
    private String specialite;

    public Ingenieur() {
    }

    public Ingenieur(String nom, String prenom, String email, String telephone, double salaire, String specialite) {
        super(nom, prenom, email, telephone, salaire);
        this.specialite = specialite;
    }

    /** Augmentation de 15 % par rapport au salaire normal. */
    @Override
    public double calculerSalaire() {
        return salaire * 1.15;
    }

    @Override
    public String toString() {
        return "Ingénieur [" + super.toString() + ", Spécialité : " + specialite + "]";
    }
}
