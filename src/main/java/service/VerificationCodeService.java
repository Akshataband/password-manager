package service;

import dao.VerificationCodeDao;
import dao.VerificationCodeDaoImpl;

public class VerificationCodeService {

    private VerificationCodeDao dao;

    public VerificationCodeService() {
        dao = new VerificationCodeDaoImpl();
    }

    public String generateCode(int userId) {

        String code =
                String.valueOf((int) (Math.random() * 900000) + 100000);

        dao.saveCode(userId, code);
        return code;
    }

    public boolean verifyCode(int userId, String code) {

        boolean valid = dao.validateCode(userId, code);

        if (valid) {
            dao.markCodeUsed(userId, code);
        }
        return valid;
    }
}
