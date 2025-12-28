package models;

public class Representant extends Commercial {
    public Representant(int id, String nom, int age, String dateEntree, double chiffreAffaire) {
        super(id, nom, age, dateEntree, chiffreAffaire, 8000); 
    }
}