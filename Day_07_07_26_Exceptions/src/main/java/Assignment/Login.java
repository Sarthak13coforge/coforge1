package Assignment;

public class Login {

    void checkPassword(String password, String confirmPassword)
            throws PasswordMismatchException {

        if (!password.equals(confirmPassword)) {

            throw new PasswordMismatchException("Password does not match.");
        }

        System.out.println("Password Matched");
    }
}