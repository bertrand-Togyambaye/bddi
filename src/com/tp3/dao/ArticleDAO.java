package com.tp3.dao;

// Importations JDBC pour la base de données
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Importations pour les listes et collections
import java.util.ArrayList;
import java.util.List;

// Importation de votre modèle
import com.tp3.model.Article;

public class ArticleDAO {

    // Configuration de la connexion à MySQL (XAMPP)
    private static final String URL = "jdbc:mysql://localhost:3306/testbdd?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = ""; 

    /**
     * Établit la connexion avec le pilote JDBC MySQL
     */
    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            try {
                // Compatibilité avec les anciens pilotes si nécessaire
                Class.forName("com.mysql.jdbc.Driver");
            } catch (ClassNotFoundException e1) {
                e1.printStackTrace();
            }
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /**
     * Question 5 : Pagination (Récupère 5 articles par page)
     */
    public List<Article> findByPage(int start, int total) throws SQLException {
        List<Article> liste = new ArrayList<>();
        String sql = "SELECT * FROM t_articles ORDER BY IdArticle LIMIT ? OFFSET ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, total);
            ps.setInt(2, start);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Article(
                        rs.getInt("IdArticle"),
                        rs.getString("Description"),
                        rs.getString("Brand"),
                        rs.getDouble("UnitaryPrice"),
                        10 
                    ));
                }
            }
        }
        return liste;
    }

    /**
     * Compte le nombre total d'articles pour la pagination
     */
    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM t_articles";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    /**
     * Question 4 : Recherche par mot-clé (Sécurisée contre injection SQL)
     */
    public List<Article> findByDescription(String motCle) throws SQLException {
        List<Article> liste = new ArrayList<>();
        String sql = "SELECT * FROM t_articles WHERE Description LIKE ? ORDER BY IdArticle";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + motCle + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Article(
                        rs.getInt("IdArticle"),
                        rs.getString("Description"),
                        rs.getString("Brand"),
                        rs.getDouble("UnitaryPrice"),
                        10
                    ));
                }
            }
        }
        return liste;
    }

    /**
     * Question 1 : Trouver un article par son ID
     */
    public Article findById(int id) throws SQLException {
        Article a = null;
        String sql = "SELECT * FROM t_articles WHERE IdArticle = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    a = new Article(
                        rs.getInt("IdArticle"),
                        rs.getString("Description"),
                        rs.getString("Brand"),
                        rs.getDouble("UnitaryPrice"),
                        10
                    );
                }
            }
        }
        return a;
    }

    /**
     * Question 2 : Mettre à jour (Update)
     */
    public void update(Article a) throws SQLException {
        String sql = "UPDATE t_articles SET Description=?, Brand=?, UnitaryPrice=? WHERE IdArticle=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getDescription());
            ps.setString(2, a.getMarque());
            ps.setDouble(3, a.getPrix());
            ps.setInt(4, a.getId());
            ps.executeUpdate();
        }
    }

    public void insert(Article a) throws SQLException {
        String sql = "INSERT INTO t_articles (Description, Brand, UnitaryPrice) VALUES (?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getDescription());
            ps.setString(2, a.getMarque());
            ps.setDouble(3, a.getPrix());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM t_articles WHERE IdArticle = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}