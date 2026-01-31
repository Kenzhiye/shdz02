package app;

public class EmailService {

    public void sendEmail(User user, String text) {
        System.out.println("Email sent to " + user.getEmail() + ": " + text);
    }
}
