package dao;

public interface SecurityQuestionDao {
    void addQuestion(int userId, String question, String answer);
    boolean validateAnswer(int userId, String question, String answer);
}
