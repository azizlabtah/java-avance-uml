package exercice4;

public class Manager extends Employe {
    private String service;

    public Manager() {
    }

    public Manager(String nom, String prenom, String email, String telephone, double salaire, String service) {
        super(nom, prenom, email, telephone, salaire);
        this.service = service;
    }

    /** Augmentation de 20 % par rapport au salaire normal. */
    @Override
    public double calculerSalaire() {
        return salaire * 1.20;
    }

    @Override
    public String toString() {
        return "Manager [" + super.toString() + ", Service : " + service + "]";
    }
}
