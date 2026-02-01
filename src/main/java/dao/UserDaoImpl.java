package dao;

import model.User;
import util.DBConnection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDaoImpl implements UserDao {

    private static final Logger logger =
            LogManager.getLogger(UserDaoImpl.class);

    @Override
    public void registerUser(User user) {
        String sql = "INSERT INTO users(name, email, master_password) VALUES (?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getMasterPassword());
            ps.executeUpdate();

        } catch (Exception e) {
            logger.error("Error registering user", e);
        }
    }

    @Override
    public User loginUser(String email, String password) {

        User user = null;
        String sql = "SELECT * FROM users WHERE email=? AND master_password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setMasterPassword(rs.getString("master_password"));
            }

        } catch (Exception e) {
            logger.error("Login error", e);
        }
        return user;
    }


    @Override
    public void updateMasterPassword(int userId, String newPassword) {
        String sql = "UPDATE users SET master_password=? WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setInt(2, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            logger.error("Error updating master password", e);
        }
    }
}
