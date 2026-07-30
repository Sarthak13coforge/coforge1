package Assignment;

public class Email {

    void checkEmail(String email) throws InvalidEmailException {

        if (!email.contains("@") || !email.endsWith(".com")) {

            throw new InvalidEmailException("Invalid Email");
        }

        System.out.println("Valid Email");
    }
}
