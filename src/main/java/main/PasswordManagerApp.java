package main;
import model.User;
import model.PasswordVault;
import service.UserService;
import service.PasswordVaultService;
import service.SecurityQuestionService;
import service.VerificationCodeService;

import util.PasswordGenerator;
import java.util.List;
import java.util.Scanner;

public class PasswordManagerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        PasswordVaultService vaultService = new PasswordVaultService();
        SecurityQuestionService securityService = new SecurityQuestionService();

        User loggedInUser = null;

        while (true) {

            System.out.println("\n====== PASSWORD MANAGER ======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Generate Password");
            System.out.println("4. Add Password");
            System.out.println("5. List All Passwords");
            System.out.println("6. View Password");
            System.out.println("7. Update Password");
            System.out.println("8. Delete Password");
            System.out.println("9. Search Password");
            System.out.println("10. Add Security Question");
            System.out.println("11. Forgot Password");
            System.out.println("12. Logout");
            System.out.println("13. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {


                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter master password: ");
                    String password = sc.nextLine();

                    userService.register(name, email, password);
                    System.out.println("Registeration successful");
                    break;


                case 2:
                    System.out.print("Enter email: ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Enter master password: ");
                    String loginPassword = sc.nextLine();

                    loggedInUser = userService.login(loginEmail, loginPassword);

                    if (loggedInUser != null) {
                        System.out.println("Login successful. Welcome " + loggedInUser.getName());
                    } else {
                        System.out.println("Invalid email or password");
                    }
                    break;

                case 3:
                    System.out.print("Enter password length: ");
                    int length = sc.nextInt();

                    System.out.print("Include numbers? (true/false): ");
                    boolean numbers = sc.nextBoolean();

                    System.out.print("Include symbols? (true/false): ");
                    boolean symbols = sc.nextBoolean();

                    sc.nextLine();

                    String generated =
                            PasswordGenerator.generatePassword(length, numbers, symbols);

                    System.out.println("Generated Password: " + generated);
                    break;

                case 4:
                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }

                    System.out.print("Enter account name: ");
                    String account = sc.nextLine();

                    System.out.print("Enter username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter password: ");
                    String accPassword = sc.nextLine();

                    vaultService.addPassword(
                            loggedInUser.getUserId(),
                            account,
                            username,
                            accPassword
                    );
                    break;


                case 5:
                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }

                    List<PasswordVault> list =
                            vaultService.listPasswords(loggedInUser.getUserId());

                    if (list.isEmpty()) {
                        System.out.println("No passwords found.");
                    } else {
                        System.out.println("Saved Accounts:");
                        for (PasswordVault v : list) {
                            System.out.println(v.getVaultId() + " - " + v.getAccountName());
                        }
                    }
                    break;


                case 6:
                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }

                    System.out.print("Enter vault id: ");
                    int vid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Re-enter master password: ");
                    String mp = sc.nextLine();

                    if (!mp.equals(loggedInUser.getMasterPassword())) {
                        System.out.println("Master password incorrect.");
                        break;
                    }

                    String viewPwd =
                            vaultService.viewPassword(vid, loggedInUser.getUserId());

                    if (viewPwd != null) {
                        System.out.println("Password: " + viewPwd);
                    } else {
                        System.out.println("Password not found.");
                    }
                    break;


                case 7:
                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }

                    System.out.print("Enter vault id: ");
                    int upId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new password: ");
                    String newPass = sc.nextLine();

                    vaultService.updatePassword(
                            upId,
                            loggedInUser.getUserId(),
                            newPass
                    );
                    break;


                case 8:
                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }

                    System.out.print("Enter vault id: ");
                    int delId = sc.nextInt();
                    sc.nextLine();

                    vaultService.deletePassword(
                            delId,
                            loggedInUser.getUserId()
                    );
                    break;


                case 9:
                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }

                    System.out.print("Enter account name to search: ");
                    String search = sc.nextLine();

                    List<PasswordVault> results =
                            vaultService.searchPassword(
                                    loggedInUser.getUserId(),
                                    search
                            );

                    if (results.isEmpty()) {
                        System.out.println("No matching accounts found.");
                    } else {
                        for (PasswordVault v : results) {
                            System.out.println(v.getVaultId() + " - " + v.getAccountName());
                        }
                    }
                    break;


                case 10:
                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }

                    System.out.print("Enter security question: ");
                    String q = sc.nextLine();

                    System.out.print("Enter answer: ");
                    String a = sc.nextLine();

                    securityService.addQuestion(
                            loggedInUser.getUserId(),
                            q,
                            a
                    );
                    break;


                case 11:
                    System.out.print("Enter user id: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter security question: ");
                    String fq = sc.nextLine();

                    System.out.print("Enter answer: ");
                    String fa = sc.nextLine();

                    if (securityService.validate(uid, fq, fa)) {

                        VerificationCodeService codeService = new VerificationCodeService();

                        String code = codeService.generateCode(uid);
                        System.out.println("Verification Code: " + code);

                        System.out.print("Enter verification code: ");
                        String enteredCode = sc.nextLine();

                        if (codeService.verifyCode(uid, enteredCode)) {

                            System.out.print("Enter NEW master password: ");
                            String resetPassword = sc.nextLine();

                            userService.resetPassword(uid, resetPassword);
                            System.out.println("Master password reset successful.");

                        } else {
                            System.out.println("Invalid or expired verification code.");
                        }

                    } else {
                        System.out.println("Security question validation failed.");
                    }
                    break;


                case 12:
                    loggedInUser = null;
                    System.out.println("Logged out successfully.");
                    break;

                case 13:
                    System.out.println("Exiting application...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
