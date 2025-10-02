package java.de.hsheilbronn.mib.group16.logger;

public class LoggerFactory {
    private static LoggerFactory instance;

    private static ConsoleLogger consoleLogger;
    private static FileLogger fileLogger;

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
                if (fileLogger == null) {
                    fileLogger = new FileLogger();
                }
                return fileLogger;
            default:
                throw new IllegalArgumentException("Unknown logger name: " + loggerName);
        }

    }
}
