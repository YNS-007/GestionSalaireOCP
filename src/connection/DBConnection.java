package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection con;

    public static Connection getConnection() {
        if (con == null) {
            try {

                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                } catch (ClassNotFoundException e) {
                    Class.forName("com.mysql.jdbc.Driver"); 
                }

                String url = "jdbc:mysql://localhost:3306/gestion_ocp";
                con = DriverManager.getConnection(url, "root", "");
                System.out.println("Connexion bien rétablie !!");
                
            } catch (ClassNotFoundException e) {
                System.err.println("ERREUR CRITIQUE : Le pilote JDBC est introuvable.");
                System.err.println("Avez-vous bien déplacé le JAR dans le CLASSPATH ?");
            } catch (SQLException ex) {
                System.err.println("Erreur SQL : " + ex.getMessage());
            }
        }
        return con;
    }
}