package dao;

public interface VerificationCodeDao {

    void saveCode(int userId, String code);

    boolean validateCode(int userId, String code);

    void markCodeUsed(int userId, String code);
}
