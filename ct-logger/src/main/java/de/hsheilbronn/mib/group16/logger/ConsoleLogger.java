package de.hsheilbronn.mib.group16.logger;
import de.hsheilbronn.mib.group16.api.LogState;
import de.hsheilbronn.mib.group16.api.Logger;

/**
 * Class that enables printing Log Messages to the Console.
 * Extends the Base Logger class and implements the LogMessage interface.
 */
public class ConsoleLogger extends LoggerFormatter implements Logger {
    private static ConsoleLogger instance;

    private ConsoleLogger() {
    }

    public static ConsoleLogger getConsoleLoggerInstance() {
        if (instance == null) {
            instance = new ConsoleLogger();
        }
        return instance;
    }

    /**
     * Overridden method from LogMessage interface to print log to console.
     */
    @Override
    public void printLog(LogState state, String message) {
        System.out.println(format(state, message));
    }

}
