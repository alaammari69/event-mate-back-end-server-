package dao;

import controllers.DBConnector;
import models.Event;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    public static void addEvent(Event event) {
        String sql = "INSERT INTO events (username, event_name, event_datetime, location, description) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, event.getUsername());
            stmt.setString(2, event.getEventName());
            stmt.setString(3, event.getEventDatetime());
            stmt.setString(4, event.getLocation());
            stmt.setString(5, event.getDescription());
            stmt.executeUpdate();
       
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Event findEvent(long eventId) {
        String sql = "SELECT * FROM events WHERE event_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, eventId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Event(
                        rs.getLong("event_id"),
                        rs.getString("username"),
                        rs.getString("event_name"),
                        rs.getString("event_datetime"),
                        rs.getString("location"),
                        rs.getString("description")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Event> getAllEvents() {
        List<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM events";
        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Event(
                        rs.getLong("event_id"),
                        rs.getString("username"),
                        rs.getString("event_name"),
                        rs.getString("event_datetime"),
                        rs.getString("location"),
                        rs.getString("description")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void updateEvent(Event event) {
        String sql = "UPDATE events SET username=?, event_name=?, event_datetime=?, location=?, description=? WHERE event_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, event.getUsername());
            stmt.setString(2, event.getEventName());
            stmt.setString(3, event.getEventDatetime());
            stmt.setString(4, event.getLocation());
            stmt.setString(5, event.getDescription());
            stmt.setLong(6, event.getEventId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteEvent(long eventId) {
        String sql = "DELETE FROM events WHERE event_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, eventId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
