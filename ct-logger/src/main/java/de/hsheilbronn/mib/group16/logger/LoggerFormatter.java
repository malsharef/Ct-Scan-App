package de.hsheilbronn.mib.group16.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import de.hsheilbronn.mib.group16.api.LogState;

/**
 * Abstract class with function to create the log date and time as well as the class path it was called from.
 *
 */
public abstract class LoggerFormatter {

    /**
     *  Formats a log message by combining the current date, log state, class path, and the message content.
     *  The resulting string follows the pattern:
     *
     * @param state a state from the {@link LogState} enum defining different cases of log types
     * @param message string message added by the user
     * @return fully combined log message
     */
    public String format(LogState state, String message) {
        return (getDate() + " " + state + ": " + getClassPath() + ": " + message);
    }

    /**
     *  Retrieves the class and method name of the caller in the current thread's stack trace.
     *
     * @return a string in the format {@code ClassName.MethodName} representing the caller,
     * or {@code "Unknown"} if the information is unavailable
     */
    private static String getClassPath() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > 4) {
            StackTraceElement caller = stackTrace[4];
            return caller.getClassName() + "." + caller.getMethodName();
        }
        return "Unknown";
    }

    /**
     * Uses {@code LocalDateTime } and {@code DateTimeFormatter} to return date in following format:
     * @return date and time in "dd.MM.yyyy, HH:mm:ss"
     */
    private static String getDate() {
        LocalDateTime time = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm:ss");
        return time.format(formatter);
    }


    }





