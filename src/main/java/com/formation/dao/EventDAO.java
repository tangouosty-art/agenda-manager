package com.formation.dao;

import com.formation.model.Event;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    public static List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT id, titre, description, date_debut, date_fin, categorie_id FROM events ORDER BY date_debut DESC";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Event event = new Event(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("description"),
                        rs.getString("date_debut"),
                        rs.getString("date_fin"),
                        rs.getInt("categorie_id")
                );
                events.add(event);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.err.println("❌ Erreur getAllEvents");
            e.printStackTrace();
        }
        return events;
    }

    public static boolean addEvent(String titre, String description, String dateDebut, String dateFin, int categorieId) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO events (titre, description, date_debut, date_fin, categorie_id) " +
                    "VALUES ('" + titre + "', '" + description + "', '" + dateDebut + "', '" + dateFin + "', " + categorieId + ")";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
            stmt.close();
            System.out.println("✅ Événement ajouté : " + titre);
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Erreur addEvent");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean deleteEvent(int id) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "DELETE FROM events WHERE id = " + id;
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(sql);
            stmt.close();
            System.out.println("✅ Événement supprimé");
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Erreur deleteEvent");
            e.printStackTrace();
            return false;
        }
    }
}

