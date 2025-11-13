package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

/**
 * Default Converter class that implements {@link Converter}
 */
public class DefaultConverter implements Converter {
    private static DefaultConverter instance;

    /**
     * Private Constructor to make sure there is only one instance of {@link DefaultConverter}
     */
    private DefaultConverter() {
    }

    /**
     * If no instance has been created yet, it creates one and returns it
     *
     * @return instance of {@link DefaultConverter}
     */
    public static DefaultConverter getInstance() {
        if (instance == null) {
            instance = new DefaultConverter();
        }
        return instance;
    }

    /**
     * Main method to convert files depending on hospital name
     * @param hospitalName  needed to know in which format to convert file
     * @param fileName      file name WITHOUT file ending
     */
    public void convert(String hospitalName, String fileName) {
        switch (hospitalName.toLowerCase()) {
            case "musterstadt 1":
                Musterstadt1Reader reader = new Musterstadt1Reader();
                Musterstadt1Writer writer = new Musterstadt1Writer();
                writer.write(reader.read(fileName),fileName);
                break;
            case "musterstadt 2":
                Musterstadt2Reader reader2 = new Musterstadt2Reader();
                Musterstadt2Writer writer2 = new Musterstadt2Writer();
                writer2.write(reader2.read(fileName),fileName);
                break;
            default:
                LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't recognize hospital name: " + hospitalName);
        }

    }
}
