package service;

import dao.SecurityQuestionDao;
import dao.SecurityQuestionDaoImpl;

public class SecurityQuestionService {

    private SecurityQuestionDao dao = new SecurityQuestionDaoImpl();

    public void addQuestion(int userId, String question, String answer) {
        dao.addQuestion(userId, question, answer);
    }

    public boolean validate(int userId, String question, String answer) {
        return dao.validateAnswer(userId, question, answer);
    }
}
