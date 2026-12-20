package exercice6;

public class Utilisateur {
    private String nom;

    public Utilisateur(String nom) {
        this.nom = nom;
    }

    public void emprunterObjet(Empruntable objet) {
        System.out.print(nom + " -> ");
        objet.emprunter();
    }

    public String getNom() { return nom; }
}
