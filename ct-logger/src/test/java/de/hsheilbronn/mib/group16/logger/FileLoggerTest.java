package de.hsheilbronn.mib.group16.logger;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileLoggerTest {

    FileLogger fileLogger = FileLogger.getFileLoggerInstance();

    @Test
    void testPrintLog() throws IOException {

        fileLogger.printLog(LogState.ERROR, "message");
        Path actualFile = Path.of("log.txt");
        List<String> actualLines = Files.readAllLines(actualFile);

        boolean found = actualLines.stream()
                .anyMatch(line -> line.endsWith("ERROR: de.hsheilbronn.mib.group16.logger.FileLoggerTest.testPrintLog: message"));

        assertTrue(found, "log incorrect");

    }

    @Test
    void testClearLog() throws IOException {
        fileLogger.clearLog();
        Path actualFile = Path.of("log.txt");
        List<String> actualLines = Files.readAllLines(actualFile);

        assertTrue(actualLines.isEmpty());
    }

}

