package de.hsheilbronn.mib.group16.logger;

public class LoggerDemo {
    public static void main(String[] args) {
        LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Hello World");
        LoggerFactory.getLogger("file").printLog(LogState.ERROR, "Hello World");

        LoggerFactory.getLogger("console").printLog(LogState.INFO, "Hello World");
        LoggerFactory.getLogger("file").printLog(LogState.INFO, "Hello World");

        LoggerFactory.getLogger("console").printLog(LogState.WARN, "Hello World");
        LoggerFactory.getLogger("file").printLog(LogState.WARN, "Hello World");

        MyDemo demo = new MyDemo();
        demo.test();

        LoggerFactory factory = LoggerFactory.getInstance();
        factory.getLogger("console").printLog(LogState.INFO, "Hello World");

        // FileLogger.getFileLoggerInstance().clearLog();


    }
}