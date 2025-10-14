package de.hsheilbronn.mib.group16.logger;

/**
 * Represents a generic logging interface for outputting log messages.
 */
public interface Logger {
    /**
     * Outputs a log message with the specified log state and content.
     *
     * @param state   a state from the {@link LogState} enum defining different cases of log types
     * @param message string message added by the user
     */
    void printLog(LogState state, String message);
}
