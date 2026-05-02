package Entites;

public class ComptePayant extends Compte {

    // Constructeur
    public ComptePayant(float solde, Personne titulaire) {
        super(solde, titulaire);
    }

    @Override
    public void verser(float mt) {
        super.verser(mt); // Ajoute l'argent
        super.retirer(mt * 5 / 100); // Prélève 5% de frais
        // actualiserUpdate() est déjà appelé par super.verser
    }
,,
    @Override
    public void retirer(float mt) {
        super.retirer(mt); // Retire l'argent
        super.retirer(mt * 5 / 100); // Prélève 5% de frais
    }

    @Override
    public String toString() {
        return "Compte Payant [" + super.toString() + " (Frais d'opération: 5%)]";
    }
}
