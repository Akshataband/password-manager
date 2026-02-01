package service;

import dao.UserDao;
import dao.UserDaoImpl;
import model.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserService {

    private static final Logger logger =
            LogManager.getLogger(UserService.class);

    private UserDao userDao = new UserDaoImpl();

    public void register(String name, String email, String password) {
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setMasterPassword(password);
        userDao.registerUser(u);
        logger.info("User registered: {}", email);
    }

    public User login(String email, String password) {
        User user = userDao.loginUser(email, password);
        if (user != null) {
            logger.info("Login successful: {}", email);
        } else {
            logger.warn("Login failed: {}", email);
        }
        return user;
    }

    public void resetPassword(int userId, String newPassword) {
        userDao.updateMasterPassword(userId, newPassword);
        logger.info("Password reset for userId {}", userId);
    }
}
