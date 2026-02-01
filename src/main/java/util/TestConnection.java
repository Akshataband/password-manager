package util;

public class TestConnection {
    public static void main(String[] args) {

        if (DBConnection.getConnection() != null) {
            System.out.println("DB Connected ✅");
        } else {
            System.out.println("DB Failed ❌");
        }
    }
}
