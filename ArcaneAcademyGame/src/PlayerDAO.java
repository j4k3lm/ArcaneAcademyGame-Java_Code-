import java.sql.*;

public class PlayerDAO {

    public void updatePlayerStats(Player player) {
        String sql = "UPDATE players SET current_xp = ?, current_gold = ?, current_hp = ?, current_mana = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, player.getXp());
            stmt.setInt(2, player.getGold());
            stmt.setInt(3, player.getHP());
            stmt.setInt(4, player.getMana());
            stmt.setInt(5, player.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error saving player stats: " + e.getMessage());
        }
    }
}