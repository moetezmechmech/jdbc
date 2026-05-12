package application.connexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {

    // ===== Paramètres de connexion =====
    private static final String LOGIN    = "root";
    private static final String PASSWORD = "";   // ton mot de passe MySQL
    private static final String URL      = "jdbc:mysql://localhost:3306/demoJDBC";

    // ===== L'objet connexion (unique - pattern Singleton) =====
    private static Connection cn;

    // ===== Bloc statique : exécuté une seule fois au démarrage =====
    static {
        try {
            // Étape 1 : Charger le driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Étape 2 : Établir la connexion
            cn = DriverManager.getConnection(URL, LOGIN, PASSWORD);
            System.out.println("Connexion réussie à demoJDBC !");

        } catch (ClassNotFoundException ex) {
            System.out.println("Erreur : Driver introuvable ! " + ex.getMessage());
        } catch (SQLException ex) {
            System.out.println("Erreur de connexion : " + ex.getMessage());
        }
    }

    // ===== Getter de la connexion =====
    public static Connection getCn() {
        return cn;
    }
}