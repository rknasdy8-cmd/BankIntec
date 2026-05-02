package Entites;

public class CompteEpargne extends Compte {
    private float taux;

    // Constructeur sans paramètre (utilise 0.6% par défaut)
    public CompteEpargne() {
        super(); // Appelle le constructeur vide de Compte
        this.taux = 0.6f;
    }

    // Constructeur complet
    public CompteEpargne(float solde, float taux, Personne titulaire) {
        super(solde, titulaire);
        this.taux = taux;
    }

    // Méthode spécifique pour l'épargne
    public void calculInterets() {
        this.solde = this.solde * (1 + taux / 100);
        actualiserUpdate(); // On met à jour la date de modification
    }

    @Override
    public String toString() {
        return "Compte Epargne [" + super.toString() + ", Taux=" + taux + "%]";
    }

    // Getters et Setters
    public float getTaux() {
        return taux;
    }

    public void setTaux(float taux) {
        this.taux = taux;
    }
}
