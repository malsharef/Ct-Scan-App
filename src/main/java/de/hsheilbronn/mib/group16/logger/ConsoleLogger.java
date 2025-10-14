package de.hsheilbronn.mib.group16.logger;

/**
 * Class that enables printing Log Messages to the Console
 * Extends the Base Logger class and implements the LogMessage interface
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
     * Overridden method from LogMessage interface to print log to console
     * Throws exception if an empty log is printed
     */
    @Override
    public void printLog(LogState state, String message) {
        System.out.println(format(state, message));
    }


}
