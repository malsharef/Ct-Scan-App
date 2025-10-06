package de.hsheilbronn.mib.group16.logger;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileLogger extends Logger implements LogMessage {
    public static final String LOG_FILE = "log.txt";
    String fullLog;


    @Override
    public void printLog() {
        try (BufferedWriter log = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            log.write(fullLog);
            log.newLine();
            System.out.println("Successful input.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());

        }
    }

    @Override
    public String format(LogState state, String message) {
        fullLog = super.format(state, message);
        return fullLog;
    }
}
