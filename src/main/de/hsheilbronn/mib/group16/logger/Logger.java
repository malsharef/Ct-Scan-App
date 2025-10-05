package de.hsheilbronn.mib.group16.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    public String format(LogState state, String message) {
        return (getDate() + " " + state + ": " + getClassPath() + ": " + message);
    }

    /*
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    String timestamp = dateFormat.format(new Date());
     */

    //Klassenpfad;
    private static String getClassPath() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > 3) {
            StackTraceElement caller = stackTrace[3];
            return caller.getClassName() + "." + caller.getMethodName();
        }
        return "Unknown";
    }

    private static String getDate() {
        LocalDateTime time = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm:ss");
        return time.format(formatter);
    }

    public static void main(String[] args) {
        // test functionality of getDate method
        System.out.println(getDate());
    }

}




