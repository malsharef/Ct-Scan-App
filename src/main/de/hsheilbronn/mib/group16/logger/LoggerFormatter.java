package de.hsheilbronn.mib.group16.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class LoggerFormatter {

    public String format(LogState state, String message) {
        return (getDate() + " " + state + ": " + getClassPath() + ": " + message);
    }


    private static String getClassPath() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > 5) {
            StackTraceElement caller = stackTrace[5];
            return caller.getClassName() + "." + caller.getMethodName();
        }
        return "Unknown";
    }

    private static String getDate() {
        LocalDateTime time = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm:ss");
        return time.format(formatter);
    }


    }





