package Entites;

import java.util.Date;

public class CompteSimple extends Compte{
    private float decouvert;

    public CompteSimple(int code, float solde, Date createdDate, Date updatedDate, float decouvert) {
        super(code, solde, createdDate, updatedDate);
        this.decouvert = decouvert;
    }

    public CompteSimple() {
        super();
    }

    public CompteSimple(int code) {
        super(code);
    }

    public CompteSimple(int code, float solde, Date createdDate, Date updatedDate) {
        super(code, solde, createdDate, updatedDate);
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
