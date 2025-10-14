package de.hsheilbronn.mib.group16.logger;

public class UnknownLoggerException extends RuntimeException {
    public UnknownLoggerException(String loggerName) {
        super("Couldn't find logger with this name: " + loggerName);
    }
}
