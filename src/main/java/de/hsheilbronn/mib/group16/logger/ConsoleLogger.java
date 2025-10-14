package de.hsheilbronn.mib.group16.logger;

/**
 * Class that enables printing Log Messages to the Console
 * Extends the Base Logger class and implements the LogMessage interface
 */
public class ConsoleLogger extends LoggerFormatter implements Logger {
    private static ConsoleLogger instance;

    private ConsoleLogger() {
    }
    public static ConsoleLogger getInstance() {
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

    /**
     * Overridden method from the Base Logger class
     * @param state enum that implies state of log message (WARN, INFO, ERROR)
     * @param message message to be printed in log
     * @return String of the full log
     */
    @Override
    public String format(LogState state, String message) {
        return super.format(state, message);
    }
}
