package de.hsheilbronn.mib.group16.logger;

import de.hsheilbronn.mib.group16.api.LogState;

public class LoggerDemo {
    public static void main(String[] args) {
        // Testing Error Logger
        LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Test Console Error");
        LoggerFactory.getLogger("file").printLog(LogState.ERROR, "Test File Error");

        // Testing Info Logger
        LoggerFactory.getLogger("console").printLog(LogState.INFO, "Test Console Info");
        LoggerFactory.getLogger("file").printLog(LogState.INFO, "Test File Info");

        // Testing Warn Logger
        LoggerFactory.getLogger("console").printLog(LogState.WARN, "Test Console Warn");
        LoggerFactory.getLogger("file").printLog(LogState.WARN, "Test File Warn");

        // Testing Logging from a different class
        MyDemo demo = new MyDemo();
        demo.test();

        // Testing clearing the logging file
        // FileLogger.getFileLoggerInstance().clearLog();

        // Testing Exception
        // factory.getLogger("Email").printLog(LogState.INFO, "Hello World");


    }
}