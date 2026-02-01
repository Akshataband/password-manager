package dao;

import model.PasswordVault;
import util.DBConnection;
import util.EncryptionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PasswordVaultDaoImpl implements PasswordVaultDao {

    @Override
    public void addPassword(int userId, String account, String username, String password) {

        String sql = "INSERT INTO password_vault (user_id, account_name, username, encrypted_password) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, account);
            ps.setString(3, username);
            ps.setString(4, EncryptionUtil.encrypt(password));

            ps.executeUpdate();
            System.out.println("Password added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<PasswordVault> getPasswordsByUser(int userId) {

        List<PasswordVault> list = new ArrayList<>();
        String sql = "SELECT * FROM password_vault WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                PasswordVault pv = new PasswordVault();
                pv.setVaultId(rs.getInt("vault_id"));
                pv.setAccountName(rs.getString("account_name"));
                pv.setUsername(rs.getString("username"));
                list.add(pv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public String getPassword(int vaultId, int userId) {

        String sql = "SELECT encrypted_password FROM password_vault WHERE vault_id=? AND user_id=?";
        String password = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vaultId);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                password = EncryptionUtil.decrypt(rs.getString("encrypted_password"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return password;
    }

    @Override
    public void updatePassword(int vaultId, int userId, String newPassword) {

        String sql = "UPDATE password_vault SET encrypted_password=? WHERE vault_id=? AND user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, EncryptionUtil.encrypt(newPassword));
            ps.setInt(2, vaultId);
            ps.setInt(3, userId);

            ps.executeUpdate();
            System.out.println("Password updated successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deletePassword(int vaultId, int userId) {

        String sql = "DELETE FROM password_vault WHERE vault_id=? AND user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vaultId);
            ps.setInt(2, userId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<PasswordVault> searchPassword(int userId, String accountName) {

        List<PasswordVault> list = new ArrayList<>();
        String sql = "SELECT * FROM password_vault WHERE user_id=? AND account_name LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, "%" + accountName + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                PasswordVault pv = new PasswordVault();
                pv.setVaultId(rs.getInt("vault_id"));
                pv.setAccountName(rs.getString("account_name"));
                pv.setUsername(rs.getString("username"));
                list.add(pv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
