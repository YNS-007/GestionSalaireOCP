package models;

public class ManutARisque extends Manutentionnaire {
    public ManutARisque(int id, String nom, int age, String dateEntree, int heures) {
        super(id, nom, age, dateEntree, heures);
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + 2000; 
    }
}