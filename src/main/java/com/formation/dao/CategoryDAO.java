package com.formation.dao;

import com.formation.model.Category;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    public static List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT id, nom, couleur FROM categories ORDER BY id";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Category cat = new Category(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("couleur")
                );
                categories.add(cat);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.err.println("❌ Erreur getAllCategories");
            e.printStackTrace();
        }
        return categories;
    }

    public static boolean addCategory(String nom, String couleur) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO categories (nom, couleur) VALUES ('" + nom + "', '" + couleur + "')";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
            stmt.close();
            System.out.println("✅ Catégorie ajoutée : " + nom);
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Erreur addCategory");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean deleteCategory(int id) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM categories WHERE id = " + id;
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
            stmt.close();
            System.out.println("✅ Catégorie supprimée");
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Erreur deleteCategory");
            e.printStackTrace();
            return false;
        }
    }
}

