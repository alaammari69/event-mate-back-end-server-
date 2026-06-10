package dao;

import controllers.DBConnector;
import models.ChatMessage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChatMessageDAO {

    public static void addMessage(ChatMessage msg) {
        String sql = "INSERT INTO chat_messages (sender_username, receiver_username, message, message_datetime) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, msg.getSenderUsername());
            stmt.setString(2, msg.getReceiverUsername());
            stmt.setString(3, msg.getMessage());
            stmt.setString(4, msg.getMessageDatetime());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ChatMessage findMessage(long messageId) {
        String sql = "SELECT * FROM chat_messages WHERE message_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, messageId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new ChatMessage(
                        rs.getLong("message_id"),
                        rs.getString("sender_username"),
                        rs.getString("receiver_username"),
                        rs.getString("message"),
                        rs.getString("message_datetime")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<ChatMessage> getAllMessages() {
        List<ChatMessage> list = new ArrayList<>();
        String sql = "SELECT * FROM chat_messages";
        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new ChatMessage(
                        rs.getLong("message_id"),
                        rs.getString("sender_username"),
                        rs.getString("receiver_username"),
                        rs.getString("message"),
                        rs.getString("message_datetime")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void updateMessage(ChatMessage msg) {
        String sql = "UPDATE chat_messages SET sender_username=?, receiver_username=?, message=?, message_datetime=? WHERE message_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, msg.getSenderUsername());
            stmt.setString(2, msg.getReceiverUsername());
            stmt.setString(3, msg.getMessage());
            stmt.setString(4, msg.getMessageDatetime());
            stmt.setLong(5, msg.getMessageId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteMessage(long messageId) {
        String sql = "DELETE FROM chat_messages WHERE message_id=?";
        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, messageId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
