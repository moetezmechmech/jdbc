package application.manager;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import application.Etudiant;
import application.connexion.Connexion;

public class EtudiantM {

    // Récupérer la connexion depuis la classe Connexion
    private Connection cn = Connexion.getCn();

    // =========================================================
    // CREATE — Ajouter un étudiant
    // =========================================================
    public boolean create(Etudiant e) {
        String sql = "INSERT INTO Etudiant (nom, prenom, sexe, filiere) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setString(3, e.getSexe());
            ps.setString(4, e.getFiliere());
            int lignes = ps.executeUpdate();
            return lignes > 0; // true si insertion réussie
        } catch (SQLException ex) {
            System.out.println("Erreur create : " + ex.getMessage());
            return false;
        }
    }

    // =========================================================
    // DELETE — Supprimer un étudiant par son id
    // =========================================================
    public boolean delete(Etudiant e) {
        String sql = "DELETE FROM Etudiant WHERE id = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, e.getId());
            int lignes = ps.executeUpdate();
            return lignes > 0;
        } catch (SQLException ex) {
            System.out.println("Erreur delete : " + ex.getMessage());
            return false;
        }
    }

    // =========================================================
    // UPDATE — Modifier un étudiant
    // =========================================================
    public boolean update(Etudiant e) {
        String sql = "UPDATE Etudiant SET nom=?, prenom=?, sexe=?, filiere=? WHERE id=?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setString(3, e.getSexe());
            ps.setString(4, e.getFiliere());
            ps.setInt(5, e.getId());
            int lignes = ps.executeUpdate();
            return lignes > 0;
        } catch (SQLException ex) {
            System.out.println("Erreur update : " + ex.getMessage());
            return false;
        }
    }

    // =========================================================
    // FIND BY ID — Trouver un étudiant par son id
    // =========================================================
    public Etudiant findById(int id) {
        String sql = "SELECT * FROM Etudiant WHERE id = ?";
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Etudiant(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("sexe"),
                    rs.getString("filiere")
                );
            }
        } catch (SQLException ex) {
            System.out.println("Erreur findById : " + ex.getMessage());
        }
        return null; // retourne null si non trouvé
    }

    // =========================================================
    // FIND ALL — Retourner la liste de tous les étudiants
    // =========================================================
    public List<Etudiant> findAll() {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT * FROM Etudiant";
        try {
            Statement stmt = cn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Etudiant e = new Etudiant(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("sexe"),
                    rs.getString("filiere")
                );
                liste.add(e);
            }
        } catch (SQLException ex) {
            System.out.println("Erreur findAll : " + ex.getMessage());
        }
        return liste;
    }
}