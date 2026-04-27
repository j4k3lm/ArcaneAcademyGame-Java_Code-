import java.sql.*;

public class InventoryDAO {

    public void addItemToPlayer(int playerId, int itemId) {
        String sql = "INSERT INTO inventory (player_id, item_id, quantity, equipped) " +
                "VALUES (?, ?, 1, false) " +
                "ON DUPLICATE KEY UPDATE quantity = quantity + 1";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, playerId);
            stmt.setInt(2, itemId);

            stmt.executeUpdate();

            System.out.println("Item added to database inventory!");

        } catch (SQLException e) {
            System.out.println("Error adding item: " + e.getMessage());
        }
    }
}