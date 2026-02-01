package service;

import dao.PasswordVaultDao;
import dao.PasswordVaultDaoImpl;
import model.PasswordVault;

import java.util.List;

public class PasswordVaultService {

    private PasswordVaultDao passwordVaultDao = new PasswordVaultDaoImpl();

    public void addPassword(int userId, String account, String username, String password) {
        passwordVaultDao.addPassword(userId, account, username, password);
    }

    public List<PasswordVault> listPasswords(int userId) {
        return passwordVaultDao.getPasswordsByUser(userId);
    }

    public String viewPassword(int vaultId, int userId) {
        return passwordVaultDao.getPassword(vaultId, userId);
    }

    public void updatePassword(int vaultId, int userId, String newPassword) {
        passwordVaultDao.updatePassword(vaultId, userId, newPassword);
    }

    public void deletePassword(int vaultId, int userId) {
        passwordVaultDao.deletePassword(vaultId, userId);
    }

    public List<PasswordVault> searchPassword(int userId, String accountName) {
        return passwordVaultDao.searchPassword(userId, accountName);
    }
}
