package dao;

import controllers.DBConnector;
import models.Notification;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    public static void addNotification(Notification notif) {
    	System.out.println("saving notif");
        String sql = "INSERT INTO notifications (username, message, is_displayed, created_at) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, notif.getUsername());
            stmt.setString(2, notif.getMessage());
            stmt.setBoolean(3, notif.isDisplayed());
            stmt.setString(4, notif.getCreatedAt());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Notification findNotification(long notificationId) {
        String sql = "SELECT * FROM notifications WHERE notification_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, notificationId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Notification(
                        rs.getLong("notification_id"),
                        rs.getString("username"),
                        rs.getString("message"),
                        rs.getBoolean("is_displayed"),
                        rs.getString("created_at")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Notification> getAllNotifications() {
        List<Notification> list = new ArrayList<>();
        String sql = "SELECT * FROM notifications";
        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Notification(
                        rs.getLong("notification_id"),
                        rs.getString("username"),
                        rs.getString("message"),
                        rs.getBoolean("is_displayed"),
                        rs.getString("created_at")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void updateNotification(Notification notif) {
        String sql = "UPDATE notifications SET username=?, message=?, is_displayed=?, created_at=? WHERE notification_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, notif.getUsername());
            stmt.setString(2, notif.getMessage());
            stmt.setBoolean(3, notif.isDisplayed());
            stmt.setString(4, notif.getCreatedAt());
            stmt.setLong(5, notif.getNotificationId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteNotification(long notificationId) {
        String sql = "DELETE FROM notifications WHERE notification_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, notificationId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
