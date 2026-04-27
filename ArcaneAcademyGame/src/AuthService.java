import java.sql.*;
import java.util.Scanner;

public class AuthService {
    private Scanner scanner = new Scanner(System.in);

    public void signUp() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String sql = "INSERT INTO players " +
                "(name, email, password, current_xp, current_gold, current_hp, current_mana, max_hp, max_mana) " +
                "VALUES (?, ?, ?, 0, 100, 100, 50, 100, 50)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, password);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Sign up successful! You can now log in.");
            }

        } catch (SQLException e) {
            System.out.println("Sign up failed: " + e.getMessage());
        }
    }

    public Player logIn() {
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String sql = "SELECT * FROM players WHERE email = ? AND password = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("Login successful!");

                return new Player(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getInt("current_xp"),
                        rs.getInt("current_gold"),
                        rs.getInt("current_hp"),
                        rs.getInt("current_mana"),
                        rs.getInt("max_hp"),
                        rs.getInt("max_mana")
                );
            } else {
                System.out.println("Invalid email or password.");
            }

        } catch (SQLException e) {
            System.out.println("Login failed: " + e.getMessage());
        }

        return null;
    }
}