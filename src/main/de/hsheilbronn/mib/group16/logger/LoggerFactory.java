package de.hsheilbronn.mib.group16.logger;

public class LoggerFactory {
    private static LoggerFactory instance;

    private static ConsoleLogger consoleLogger;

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
        switch (loggerName.toLowerCase()) {
            case "console":
                if (consoleLogger == null) {
                    consoleLogger = new ConsoleLogger();
                }
                return consoleLogger;
            case "file":
               return FileLogger.getFileLoggerInstance();
            default:
                throw new IllegalArgumentException("Unknown logger name: " + loggerName);
        }

    }
}
