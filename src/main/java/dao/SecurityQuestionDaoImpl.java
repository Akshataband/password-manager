package dao;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SecurityQuestionDaoImpl implements SecurityQuestionDao {

    @Override
    public void addQuestion(int userId, String question, String answer) {

        String sql = "INSERT INTO security_questions(user_id, question, answer_hash) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, question);
            ps.setString(3, answer);

            ps.executeUpdate();
            System.out.println("Security question added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean validateAnswer(int userId, String question, String answer) {

        String sql = "SELECT * FROM security_questions WHERE user_id=? AND question=? AND answer_hash=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, question);
            ps.setString(3, answer);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
