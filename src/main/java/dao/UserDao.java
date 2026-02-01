package dao;

import model.User;

public interface UserDao {

    void registerUser(User user);

    User loginUser(String email, String password);

    void updateMasterPassword(int userId, String newPassword);
}
