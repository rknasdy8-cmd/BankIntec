package Entites;

import java.time.LocalDate;

public abstract class Compte {
    private int code;
    protected float solde;
    private static int nbComptes;
    private LocalDate dateCreation;
    private LocalDate dateUpdate;
    public Compte(float solde) {
        ++nbComptes;
        this.code = nbComptes;
        this.solde = solde;
        this.dateCreation = LocalDate.now();
        this.dateUpdate = LocalDate.now();
    }
    public Compte() {
        ++nbComptes;
        this.code = nbComptes;
        this.solde = 0;
        this.dateCreation = LocalDate.now();
        this.dateUpdate = LocalDate.now();
    }
    protected void actualiserUpdate() {
        this.dateUpdate = LocalDate.now();
    }
        public void verser (float mt){
            solde+=mt;
            actualiserUpdate();
        }
    public void retirer(float mt){
        if(mt<solde) solde-=mt;
    }
    public String toString() {
        return ("Code=" + code + " Solde=" + solde + "Créé le=" + dateUpdate);
    }
}
