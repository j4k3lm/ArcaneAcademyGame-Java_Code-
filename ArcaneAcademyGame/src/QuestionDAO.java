import java.sql.*;
import java.util.*;

public class QuestionDAO {

    public List<Question> getQuestionsByEventId(int eventId) {
        List<Question> questions = new ArrayList<>();

        String sql = "SELECT * FROM questions WHERE event_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, eventId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Question question = new Question(
                        rs.getInt("id"),
                        rs.getString("text")
                );

                loadChoices(question);

                questions.add(question);
            }

        } catch (SQLException e) {
            System.out.println("Error loading questions: " + e.getMessage());
        }

        return questions;
    }

    private void loadChoices(Question question) {
        String sql = "SELECT * FROM choices WHERE question_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, question.getId());

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Choice choice = new Choice(
                        rs.getString("text"),
                        rs.getBoolean("is_correct")
                );

                question.addChoice(choice);
            }

        } catch (SQLException e) {
            System.out.println("Error loading choices: " + e.getMessage());
        }
    }
}