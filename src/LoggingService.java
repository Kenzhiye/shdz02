package app;

public class LoggingService {

    public void log(String message) {
        String connectionString = DatabaseConfig.CONNECTION_STRING;
        System.out.println("Write log to DB: " + message);
    }
}
