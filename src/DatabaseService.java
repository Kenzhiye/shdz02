package app;

public class DatabaseService {

    public void connect() {
        String connectionString = DatabaseConfig.CONNECTION_STRING;
        System.out.println("Connecting to DB: " + connectionString);
    }
}
