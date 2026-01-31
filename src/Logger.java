package app;

public class Logger {

    public enum LogLevel {
        ERROR, WARNING, INFO
    }

    public static void log(LogLevel level, String message) {
        System.out.println(level.name() + ": " + message);
    }

    public static void error(String message) {
        log(LogLevel.ERROR, message);
    }

    public static void warning(String message) {
        log(LogLevel.WARNING, message);
    }

    public static void info(String message) {
        log(LogLevel.INFO, message);
    }
}
