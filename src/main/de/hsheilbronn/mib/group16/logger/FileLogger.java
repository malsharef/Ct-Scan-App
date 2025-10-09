package de.hsheilbronn.mib.group16.logger;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Class that enables printing Log Messages into a file (log.txt)
 * Extends the Base Logger class and implements the LogMessage interface
 */
public class FileLogger extends LoggerFormatter implements Logger {
    private static final String LOG_FILE = "log.txt";
    private static FileLogger fileLoggerInstance;

    private FileLogger() {

    }

    /**
     * Gets file logger instance.
     * Ensures only one instance of FileLogger exists
     *
     * @return the file logger instance
     */
    public static FileLogger getFileLoggerInstance() {
        if (fileLoggerInstance == null) {
            fileLoggerInstance = new FileLogger();
        }
        return fileLoggerInstance;
    }

    /**
     * Overridden method from LogMessage interface to write log to file as long as log isn't empty
     * Starts a new line after writing
     * Throws exception if an IOException occurs
     * @param state   enum that implies state of log message (WARN, INFO, ERROR)
     * @param message message to be printed in log
     */
    @Override
    public void printLog(LogState state, String message) {
        String fullLog = format(state, message);
        try (BufferedWriter log = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            log.write(fullLog);
            log.newLine();

        } catch (IOException e) {
            System.out.println("Error writing in file: " + e.getMessage());
        }
    }

    /**
     * Overridden method from the Base Logger class
     *
     * @param state   enum that implies state of log message (WARN, INFO, ERROR)
     * @param message message to be printed in log
     * @return String of the full log
     */
    @Override
    public String format(LogState state, String message) {
        return super.format(state, message);
    }


    /**
     * Method to clear all logs in the file
     */
    public void clearLog() {
        try (BufferedWriter log = new BufferedWriter(new FileWriter(LOG_FILE, false))) {

        } catch (IOException e) {
            System.out.println("Error clearing file: " + e.getMessage());
        }
    }
}

