package app;

public class Main {
    public static void main(String[] args) {

        Logger.info("Приложение запущено");

        DatabaseService db = new DatabaseService();
        db.connect();

        NumbersUtil.processNumbers(new int[]{-1, 2, 3, 0, 5});
        System.out.println("10 / 2 = " + NumbersUtil.divide(10, 2));

        User user = new User("Kenji", "kenji@mail.com", "Tokyo");

        new UserRepository().save(user);
        new EmailService().sendEmail(user, "Hello!");
        new AddressLabelPrinter().print(user);

        new PdfReportGenerator().generate();
    }
}
