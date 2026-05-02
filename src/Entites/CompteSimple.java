package Entites;

public final class CompteSimple extends Compte {
    private float decouvert;

    public CompteSimple(float s, float decouvert) {
        super(s);
        this.decouvert = decouvert;
    }

    public CompteSimple() {
        super();
    }

    @Override
    public void retirer(float mt) {
        if (solde + decouvert >= mt) {
            solde -= mt;
            actualiserUpdate();
        } else {
            System.out.println("Dépassement du découvert autorisé");
        }
    }

    @Override
    public String toString() {
        return "Compte Simple [" + super.toString() + ", Decouvert=" + decouvert + "]";
    }
}
