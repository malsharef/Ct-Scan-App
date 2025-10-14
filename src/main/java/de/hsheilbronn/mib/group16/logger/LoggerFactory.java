package de.hsheilbronn.mib.group16.logger;

public class LoggerFactory {
    private static LoggerFactory instance;

    private LoggerFactory() {
        // private Konstruktor -> Singleton
    }

    public static LoggerFactory getInstance() {
        if (instance == null) {
            instance = new LoggerFactory();
        }
        return instance;
    }

    public static Logger getLogger(String loggerName) {
        return switch (loggerName.toLowerCase()) {
            case "console" -> ConsoleLogger.getInstance();
            case "file" -> FileLogger.getFileLoggerInstance();
            default -> throw new IllegalArgumentException("Unknown logger name: " + loggerName);
        };
    }
}
