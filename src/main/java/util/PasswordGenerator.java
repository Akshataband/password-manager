package util;

import java.util.Random;

public class PasswordGenerator {

    private static final String LETTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()_+-=";

    public static String generatePassword(int length, boolean useNumbers, boolean useSymbols) {

        String chars = LETTERS;

        if (useNumbers) {
            chars += NUMBERS;
        }
        if (useSymbols) {
            chars += SYMBOLS;
        }

        Random random = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());
            password.append(chars.charAt(index));
        }

        return password.toString();
    }
}
