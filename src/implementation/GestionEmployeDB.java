package implementation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import connection.DBConnection;
import models.*;

public class GestionEmployeDB {

    public static void addEmployee(Employe e, String type, double value, boolean risk) {
        String sql = "INSERT INTO Employe (nom, age, date_entree, type_employe, valeur, salaire, a_risque) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, e.getNom().replace("L'employé ", "")); 
            stmt.setInt(2, e.getAge());
            stmt.setString(3, e.getDateEntree());
            stmt.setString(4, type);
            stmt.setDouble(5, value);
            stmt.setDouble(6, e.calculerSalaire());
            stmt.setBoolean(7, risk);

            stmt.executeUpdate();
            System.out.println("Employé ajouté avec succès !");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }


    public static List<Employe> getAllEmployees() {
        List<Employe> employees = new ArrayList<>();
        String sql = "SELECT * FROM Employe";

        try (Statement stmt = DBConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                int age = rs.getInt("age");
                String date = rs.getString("date_entree");
                String type = rs.getString("type_employe");
                double value = rs.getDouble("valeur");
                boolean risk = rs.getBoolean("a_risque");

   
                Employe e = createEmployeFromType(id, nom, age, date, type, value, risk);
                if (e != null) {
                    employees.add(e);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return employees;
    }


    public static void updateEmployee(int id, String name, int age, String date, double value, boolean risk) {
        String sql = "UPDATE Employe SET nom=?, age=?, date_entree=?, valeur=?, a_risque=?, salaire=? WHERE id=?";


        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, date);
            stmt.setDouble(4, value);
            stmt.setBoolean(5, risk);

             stmt.setDouble(6, 0.0); 
            stmt.setInt(7, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Employé mis à jour avec succès (ID: " + id + ")");
            } else {
                System.out.println("Aucun employé trouvé avec l'ID: " + id);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }


    public static void deleteEmployee(int id) {
        String sql = "DELETE FROM Employe WHERE id=?";

        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Employé supprimé avec succès (ID: " + id + ")");
            } else {
                System.out.println("Aucun employé trouvé avec l'ID: " + id);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }


    public static double getAverageSalary() {
        String sql = "SELECT AVG(salaire) AS moyenne FROM Employe";
        try (Statement stmt = DBConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getDouble("moyenne");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return 0.0;
    }


    private static Employe createEmployeFromType(int id, String nom, int age, String date, String type, double val, boolean risk) {
        if (type == null) return null;
        
        switch (type.toUpperCase()) {
            case "VENDEUR":
                return new Vendeur(id, nom, age, date, val);
            case "REPRESENTANT":
                return new Representant(id, nom, age, date, val);
            case "PRODUCTEUR":
                return risk ? new ProdARisque(id, nom, age, date, (int)val) 
                            : new Producteur(id, nom, age, date, (int)val);
            case "MANUTENTIONNAIRE":
                return risk ? new ManutARisque(id, nom, age, date, (int)val) 
                            : new Manutentionnaire(id, nom, age, date, (int)val);
            default:
                return null;
        }
    }
}