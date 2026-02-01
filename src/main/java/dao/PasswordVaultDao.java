package dao;

import model.PasswordVault;
import java.util.List;

public interface PasswordVaultDao {

    void addPassword(int userId, String account, String username, String password);

    List<PasswordVault> getPasswordsByUser(int userId);

    String getPassword(int vaultId, int userId);

    void updatePassword(int vaultId, int userId, String newPassword);

    void deletePassword(int vaultId, int userId);

    List<PasswordVault> searchPassword(int userId, String accountName);
}
