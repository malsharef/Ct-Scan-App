package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.Converter;
import de.hsheilbronn.mib.group16.api.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

/**
 * Default de.hsheilbronn.mib.group16.api.Converter class that implements {@link Converter}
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
     * Musterstadt 1: Converts bin and txt file into ct
     * Musterstadt 2: Converts ct file into bin and txt
     *
     * @param hospitalName needed to know in which format to convert file
     * @param fileName     file name WITHOUT file ending
     */
    public void convert(String hospitalName, String fileName) {
        if (fileName.endsWith(".ct") || fileName.endsWith(".bin") || fileName.endsWith(".txt")) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Invalid file name.");

            throw new IllegalArgumentException("Please make sure the input file doesn't contain any file ending (no .txt / .bin / .ct)");

        }
        switch (hospitalName.toLowerCase()) {
            case "musterstadt 1":
                Musterstadt1Writer.getInstance().write(Musterstadt1Reader.getInstance().read(fileName), fileName);
                break;
            case "musterstadt 2":
                Musterstadt2Writer.getInstance().write(Musterstadt2Reader.getInstance().read(fileName), fileName);
                break;
            default:
                LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't recognize hospital name: " + hospitalName);
        }

    }
}

