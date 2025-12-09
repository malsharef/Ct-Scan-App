package de.hsheilbronn.mib.group16.logger;
import de.hsheilbronn.mib.group16.api.LogState;
import de.hsheilbronn.mib.group16.api.Logger;

/**
 * Class to test different class path
 */
public class MyDemo {
    private static final Logger logger = LoggerFactory.getLogger("console");

    public void test() {
        logger.printLog(LogState.INFO, "Testing logging");
    }
}
