package de.hsheilbronn.mib.group16.logger;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FileLoggerTest {
    FileLogger fileLogger;

    @Test
    void testGetFileLoggerInstance() {
        FileLogger result = FileLogger.getFileLoggerInstance();
        Assertions.assertEquals(null, result);
    }

    @Test
    void testPrintLog() {
        fileLogger.printLog(LogState.ERROR, "message");
    }

    @Test
    void testClearLog() {
        fileLogger.clearLog();
    }

    @Test
    void testFormat() {
        String result = fileLogger.format(LogState.ERROR, "message");
        Assertions.assertEquals("replaceMeWithExpectedResult", result);
    }
}

