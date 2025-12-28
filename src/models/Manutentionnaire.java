package models;

public class Manutentionnaire extends Employe {
    protected int heures;

    public Manutentionnaire(int id, String nom, int age, String dateEntree, int heures) {
        super(id, nom, age, dateEntree);
        this.heures = heures;
    }

    @Override
    public double calculerSalaire() {
        return heures * 650; 
    }
}