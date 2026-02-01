package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class VerificationCodeDaoImpl implements VerificationCodeDao {

    @Override
    public void saveCode(int userId, String code) {

        String sql =
                "INSERT INTO verification_codes (user_id, code, expiry_time) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, code);
            ps.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now().plusMinutes(5)));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean validateCode(int userId, String code) {

        String sql =
                "SELECT 1 FROM verification_codes " +
                        "WHERE user_id=? AND code=? AND is_used=FALSE AND expiry_time >= NOW()";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, code);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public void markCodeUsed(int userId, String code) {

        String sql =
                "UPDATE verification_codes SET is_used=TRUE WHERE user_id=? AND code=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, code);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
