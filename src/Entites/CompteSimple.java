package Entites;

public final class CompteSimple extends Compte {
    private float decouvert;
    public CompteSimple(float s.float d){
        super(s);
        this.decouvert=d;
    }
    public void retirer(float mt) {
        if(mt+decouvert>solde)
            solde-=mt;
    }

    public String toString() {
        return("Compte Simple "+super.toString()+"Decouvert="+decouvert);
    }
}