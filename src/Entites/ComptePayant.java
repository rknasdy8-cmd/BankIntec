package Entites;

import java.util.Date;

public class ComptePayant extends Compte {

    public ComptePayant(int code, float solde, Date createdDate, Date updatedDate) {
        super(code, solde, createdDate, updatedDate);
    }

    public ComptePayant() {
        super();
    }

    public ComptePayant(int code) {
        super(code);
    }

    @Override
    public void verser(float mt) {
        super.verser(mt);
    }

    @Override
    public void retirer(float mt) {
        super.retirer(mt);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
