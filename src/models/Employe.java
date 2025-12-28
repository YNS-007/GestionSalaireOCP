package models;

public abstract class Employe {
    protected int id;
    private String nom;
    private int age;
    private String dateEntree;

    public Employe(int id, String nom, int age, String dateEntree) {
        this.id = id;
        this.nom = nom;
        this.age = age;
        this.dateEntree = dateEntree;
    }

    public abstract double calculerSalaire();

    public String getNom() { return "L'employé " + nom; } 
    public int getId() { return id; }
    public int getAge() { return age; }
    public String getDateEntree() { return dateEntree; }
    public void setId(int id) { this.id = id; }
}