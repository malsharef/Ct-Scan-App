package java.de.hsheilbronn.mib.group16.logger;

public class FileLogger extends Logger implements LogMessage {
    String fullLog;

    @Override
    public void printLog(String log) {

    }

    @Override
    public String format(LogState state, String message) {
        fullLog = super.format(state, message);
        return fullLog;
    }
}
