package dao;

import controllers.DBConnector;
import models.FriendShip;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FriendShipDAO {

    public static void addFriend(FriendShip friend) {
        String sql = "INSERT INTO friends (user1, user2, created_at) VALUES (?, ?, ?)";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, friend.getUser1());
            stmt.setString(2, friend.getUser2());
            stmt.setString(3, friend.getCreatedAt());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static FriendShip findFriend(String user1, String user2) {
        String sql = "SELECT * FROM friends WHERE user1=? AND user2=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user1);
            stmt.setString(2, user2);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new FriendShip(
                        rs.getString("user1"),
                        rs.getString("user2"),
                        rs.getString("created_at")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<FriendShip> getAllFriends() {
        List<FriendShip> list = new ArrayList<>();
        String sql = "SELECT * FROM friends";
        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new FriendShip(
                        rs.getString("user1"),
                        rs.getString("user2"),
                        rs.getString("created_at")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void deleteFriend(String user1, String user2) {
        String sql = "DELETE FROM friends WHERE user1=? AND user2=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user1);
            stmt.setString(2, user2);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
