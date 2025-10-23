package de.hsheilbronn.mib.group16.logger;

/**
 * Unknown logger exception in case logger wasn't found or not added yet
 */
public class UnknownLoggerException extends RuntimeException {
    public UnknownLoggerException(String loggerName) {
        super("Couldn't find logger with this name: " + loggerName);
    }
}
