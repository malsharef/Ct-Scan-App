package de.hsheilbronn.mib.group16.logger;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import de.hsheilbronn.mib.group16.api.LogState;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link FileLogger}
 */
class FileLoggerTest {

    /**
     * Instance of {@link FileLogger}
     */
    FileLogger fileLogger = FileLogger.getFileLoggerInstance();

    /**
     * Tests file logging functionality by comparing expected and actual log entries.
     *
     * @throws IOException for errors while reading/writing files using BufferedReader/Writer
     */
    @Test
    void testPrintLog() throws IOException {

        fileLogger.printLog(LogState.ERROR, "message");
        Path actualFile = Path.of("log.txt");
        List<String> actualLines = Files.readAllLines(actualFile);

        boolean found = actualLines.stream()
                .anyMatch(line -> line.endsWith("ERROR: de.hsheilbronn.mib.group16.logger.FileLoggerTest.testPrintLog: message"));

        assertTrue(found, "log incorrect");

    }

    /**
     * Test clear log by checking if the log file is empty after clearing.
     *
     * @throws IOException for errors while reading/writing files using BufferedReader/Writer
     */
    @Test
    void testClearLog() throws IOException {
        fileLogger.clearLog();
        Path actualFile = Path.of("log.txt");
        List<String> actualLines = Files.readAllLines(actualFile);

        assertTrue(actualLines.isEmpty());
    }

}

