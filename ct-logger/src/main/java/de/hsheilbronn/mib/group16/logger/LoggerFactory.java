package de.hsheilbronn.mib.group16.logger;
import de.hsheilbronn.mib.group16.api.Logger;

/**
 *  A factory class for creating and managing {@link Logger} instances.
 */
public class LoggerFactory {
    private static LoggerFactory instance;

    private LoggerFactory() {
        // private Konstruktor -> Singleton
    }

    /**
     * Gets only one instance of the LoggerFactory
     *
     * @return oe instance of the LoggerFactory
     */
    public static LoggerFactory getInstance() {
        if (instance == null) {
            instance = new LoggerFactory();
        }
        return instance;
    }

    /**
     * Returns a logger instance based on the specified logger name.
     * This method supports multiple types of loggers, such as console and file loggers.
     * Additional logger types can be added by extending the switch statement.
     *
     * @param loggerName the logger name ex: console, file
     * @return an instance of the logger
     * @throws UnknownLoggerException if logger doesnt exist
     */
    public static Logger getLogger(String loggerName) {
        return switch (loggerName.toLowerCase()) {
            case "console" -> ConsoleLogger.getConsoleLoggerInstance();
            case "file" -> FileLogger.getFileLoggerInstance();
            default -> throw new UnknownLoggerException(loggerName);
        };
    }
}
