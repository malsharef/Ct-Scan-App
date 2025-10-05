package java.de.hsheilbronn.mib.group16.logger;

/**
 * Class that enables printing Log Messages to the Console
 * Extends the Base Logger class and implements the LogMessage interface
 */
public class ConsoleLogger extends Logger implements LogMessage {
    String fullLog;

    /**
     * Overridden method from LogMessage interface to print log to console
     * Throws exception if an empty log is printed
     */
    @Override
    public void printLog() {
        if (fullLog == null) {
            throw new IllegalArgumentException("Could not print full log");
        }
        System.out.println(fullLog);
    }

    /**
     * Overridden method from the Base Logger class
     * @param state enum that implies state of log message (WARN, INFO, ERROR)
     * @param message message to be printed in log
     * @return String of the full log
     */
    @Override
    public String format(LogState state, String message) {
        return fullLog = super.format(state, message);
    }
}
