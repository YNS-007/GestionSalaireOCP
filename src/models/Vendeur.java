package models;

public class Vendeur extends Commercial {
    public Vendeur(int id, String nom, int age, String dateEntree, double chiffreAffaire) {
        super(id, nom, age, dateEntree, chiffreAffaire, 4000); 
    }
}