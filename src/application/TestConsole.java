package application;

import java.util.List;
import connection.DBConnection;
import implementation.GestionEmployeDB;
import models.Employe;
import models.Vendeur;

public class TestConsole {

    public static void main(String[] args) {
        
        DBConnection.getConnection();

        Employe e = new Vendeur(1, "Aicha", 30, "2020-05-10", 50000);

        GestionEmployeDB.addEmployee(e, "VENDEUR", 50000, false);

        List<Employe> list = GestionEmployeDB.getAllEmployees();

        for (Employe emp : list) {
            System.out.println(
                "ID: " + emp.getId() + 
                " | Nom: " + emp.getNom() + 
                " | Age: " + emp.getAge() + 
                " | Date entrée: " + emp.getDateEntree() + 
                " | Salaire: " + emp.calculerSalaire()
            );
        }
    }
}