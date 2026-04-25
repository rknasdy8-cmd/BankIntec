package Entites;
public abstract class Compte {
    private int code ;
    protected float solde;
    private static int nbComptes;
    public Compte(float solde) {
        ++nbComptes;
        code = nbComptes;
        this.solde = 0;
    }
        public void verser (float mt){
            solde+=mt;
        }
    public void retirer(float mt){
        if(mt<solde) solde-=mt;
    }
    public String toString() {
        return ("Code=" + code + " Solde=" + solde);
    }
}
