package ProjetCommun;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String URL = "jdbc:mysql://localhost:3306/ma_base";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static Utilisateur verifierUtilisateur(String email, String password) {
        String query = "SELECT * FROM utilisateur WHERE email = ? AND motDePasse = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {     
            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                String prenom = rs.getString("prenom");
                String nom = rs.getString("nom");
                String role = rs.getString("role");
                switch (role.toLowerCase()) {
                    case "enseignant":
                        return new Enseignant(prenom, nom, email, id, password);
                    case "responsable":
                        return new Responsable(prenom, nom, email, id, password, role);
                    case "chef_departement":
                        return new Chef_Departement(prenom, nom, email, id, password, role);
                    default:
                        return new Utilisateur(prenom, nom, email, id, password, role);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erreur de connexion à la base de données : " + e.getMessage());
        }
        return null;
    }
    
    public static List<Enseignant> getAllEnseignants() {
        List<Enseignant> enseignantsList = new ArrayList<>();
        String sql = "SELECT * FROM utilisateur WHERE role = 'enseignant' ";  
        try (Connection conn = getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String prenom = rs.getString("prenom");
                String nom = rs.getString("nom");
                String email = rs.getString("email");
                String motDePasse = rs.getString("motDePasse");
                Enseignant enseignant = new Enseignant(prenom, nom, email, id, motDePasse);
                enseignant.setId(rs.getInt("id"));
                enseignantsList.add(enseignant);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return enseignantsList;
    }


    public static boolean verifierAncienMotDePasse(int userId, String ancienMotDePasse) {
        String sql = "SELECT * FROM utilisateur WHERE id = ? AND motDePasse = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setString(2, ancienMotDePasse);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

   
    public static boolean mettreAJourMotDePasse(int userId, String nouveauMotDePasse) {
        String sql = "UPDATE utilisateur SET motDePasse = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nouveauMotDePasse);
            stmt.setInt(2, userId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean ajouterSeance(Seance seance) {
        String sql = "INSERT INTO seance (contenu, date, valide, cours_id, titre, heure) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, seance.getContenu());
            stmt.setDate(2, java.sql.Date.valueOf(seance.getDate()));
            stmt.setBoolean(3, seance.isValide());
            stmt.setInt(4, seance.getCours().getId());
            stmt.setString(5, seance.getTitre());
            stmt.setString(6, seance.getHeure());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0; 
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static List<Cours> getCoursParEnseignant(int idEnseignant) {
        List<Cours> listeCours = new ArrayList<>();
        String sql = "SELECT * FROM cours WHERE enseignant_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)) {
             stmt.setInt(1, idEnseignant);
             ResultSet rs = stmt.executeQuery();
             if (!rs.next()) {
                 System.out.println("Aucun cours trouvé pour l'enseignant ID: " + idEnseignant);
             } else {
                 rs.beforeFirst();
                 while (rs.next()) {
                     int id = rs.getInt("id");
                     String titre = rs.getString("titre");
                     String description = rs.getString("description");
                     Enseignant enseignant = getEnseignantParId(idEnseignant);

                     Cours cours = new Cours(titre, description, enseignant);
                     cours.setId(id);
                     listeCours.add(cours);
                 }
             }

         } catch (SQLException e) {
             System.out.println("Erreur lors de la récupération des cours : " + e.getMessage());
         }

         return listeCours;
    }
    
    public static List<Seance> getSeancesParEnseignant(int enseignantId) {
        List<Seance> seances = new ArrayList<>();
        String sql = "SELECT s.* FROM seance s JOIN cours c ON s.cours_id = c.id WHERE c.enseignant_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, enseignantId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                LocalDate dateSeance = rs.getDate("date").toLocalDate();
                Cours cours = DatabaseManager.getCoursParId(rs.getInt("cours_id"));
                Seance seance = new Seance(
                    rs.getString("contenu"),
                    dateSeance,
                    rs.getBoolean("valide"),
                    cours,
                    rs.getString("titre"),
                    rs.getString("heure")
                );
                seance.setId(rs.getInt("id"));
                seances.add(seance);
            }

        } catch (SQLException e) {
            e.printStackTrace(); 
        }

        return seances;
    }
  
    public static Cours getCoursParId(int id) {
        String sql = "SELECT * FROM cours WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int enseignantId = rs.getInt("enseignant_id");
                Enseignant enseignant = getEnseignantParId(enseignantId);
                return new Cours(
                    rs.getInt("id"),
                    rs.getString("titre"),
                    rs.getString("description"),
                    enseignant
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public static Enseignant getEnseignantParId(int id) {
        String sqlUtilisateur = "SELECT * FROM utilisateur WHERE id = ? AND role = 'enseignant'";
        String sqlCours = "SELECT * FROM cours WHERE enseignant_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmtUtilisateur = conn.prepareStatement(sqlUtilisateur);
             PreparedStatement stmtCours = conn.prepareStatement(sqlCours)) {

            stmtUtilisateur.setInt(1, id);
            ResultSet rsUtilisateur = stmtUtilisateur.executeQuery();

            if (rsUtilisateur.next()) {
                Enseignant enseignant = new Enseignant(
                    rsUtilisateur.getString("prenom"),             
                    rsUtilisateur.getString("nom"),
                    rsUtilisateur.getString("email"),
                    rsUtilisateur.getInt("id"),
                    rsUtilisateur.getString("motdepasse")
                );

                stmtCours.setInt(1, id);
                ResultSet rsCours = stmtCours.executeQuery();
                while (rsCours.next()) {
                    Cours cours = new Cours(
                        rsCours.getInt("id"),
                        rsCours.getString("titre"),
                        rsCours.getString("description"),
                        enseignant 
                    );
                    enseignant.ajouterCours(cours); 
                }
                return enseignant;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; 
    }
    
    
    public static boolean mettreAJourValidationSeance(int seanceId, boolean valide) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement("UPDATE seance SET valide = ? WHERE id = ?")) {
            stmt.setBoolean(1, valide);
            stmt.setInt(2, seanceId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static List<Seance> getToutesLesSeances() {
        List<Seance> seances = new ArrayList<>();
        String query = "SELECT s.id, s.titre AS titre_seance, s.contenu, s.date, s.heure, s.valide, \r\n"
        		+ "       c.id AS cours_id, c.titre AS titre_cours, c.description, \r\n"
        		+ "       e.id AS enseignant_id, e.nom AS enseignant_nom, e.prenom AS enseignant_prenom, e.email AS enseignant_email, e.motdepasse AS enseignant_motdepasse\r\n"
        		+ "FROM seance s \r\n"
        		+ "JOIN cours c ON s.cours_id = c.id \r\n"
        		+ "JOIN utilisateur e ON c.enseignant_id = e.id" ; 
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
            	Enseignant enseignant = new Enseignant(
            		    rs.getString("enseignant_prenom"),
            		    rs.getString("enseignant_nom"),
            		    rs.getString("enseignant_email"),
            		    rs.getInt("enseignant_id"),
            		    rs.getString("enseignant_motdepasse")
            		);
                Cours cours = new Cours(
                    rs.getInt("cours_id"),
                    rs.getString("titre_cours"),
                    rs.getString("description"),
                    enseignant
                );
                Seance seance = new Seance(
                    rs.getString("contenu"),
                    rs.getDate("date").toLocalDate(),
                    rs.getBoolean("valide"),
                    cours,
                    rs.getString("titre_seance"),
                    rs.getString("heure")
                );
                seance.setId(rs.getInt("id"));

                seances.add(seance);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return seances;
    }
    
    public static void validerSeance(Seance seance) {
        String query = "UPDATE seance SET valide = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setBoolean(1, true);
            stmt.setInt(2, seance.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    public static boolean supprimerSeance(int seanceId) {
        String sql = "DELETE FROM seance WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, seanceId);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static List<Seance> getSeancesParCours(int coursId) {
        List<Seance> seances = new ArrayList<>();
        String sql = "SELECT * FROM seance WHERE cours_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, coursId);
            try (ResultSet rs = stmt.executeQuery()) {
                Cours cours =DatabaseManager.getCoursById(coursId);

                while (rs.next()) {
                    Seance s = new Seance(
                        rs.getString("contenu"),
                        rs.getDate("date").toLocalDate(),
                        rs.getBoolean("valide"),
                        cours ,
                        rs.getString("titre"),
                        rs.getString("heure")
                    );
                    seances.add(s);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return seances;
    }

    public static Cours getCoursById(int id) {
        String sql = "SELECT * FROM cours WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Cours(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("description"),
                        null
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
           }

        return null;
      } 
    
    
    public static boolean creerCompte(String prenom, String nom, String email, String motDePasse, String role) {
        String sql = "INSERT INTO utilisateur (prenom, nom, email, motDePasse, role) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, prenom);
            stmt.setString(2, nom);
            stmt.setString(3, email);
            stmt.setString(4, motDePasse);
            stmt.setString(5, role);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur lors de la création du compte : " + e.getMessage());
            return false;
        }
    }

 }
