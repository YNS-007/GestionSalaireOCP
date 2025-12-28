package models;

public class Producteur extends Employe {
    protected int unites;

    public Producteur(int id, String nom, int age, String dateEntree, int unites) {
        super(id, nom, age, dateEntree);
        this.unites = unites;
    }

    @Override
    public double calculerSalaire() {
        return unites * 5; 
    }
}