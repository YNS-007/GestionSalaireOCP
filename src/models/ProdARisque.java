package models;

public class ProdARisque extends Producteur {
    public ProdARisque(int id, String nom, int age, String dateEntree, int unites) {
        super(id, nom, age, dateEntree, unites);
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + 2000; 
    }
}