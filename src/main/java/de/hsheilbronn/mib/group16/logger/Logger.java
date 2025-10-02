package java.de.hsheilbronn.mib.group16.logger;

public class Logger {

    public String format(LogState state, String message) {
        String result = null;
        return result;
    }

    /*
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    String timestamp = dateFormat.format(new Date());
     */

    //Klassenpfad;
    public static String classPath( String path) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > 3) {
            StackTraceElement caller = stackTrace[3];
            return caller.getClassName() + "." + caller.getMethodName();
        }
        return "Unknown";
    }
    }




