package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

public class DefaultConverter implements Converter {
    private static DefaultConverter instance;

    private DefaultConverter() {
    }

    public static DefaultConverter getInstance() {
        if (instance == null) {
            instance = new DefaultConverter();
        }
        return instance;
    }

    public void convert(String hospitalName, String fileName) {
        switch (hospitalName.toLowerCase()) {
            case "musterstadt 1":
                Musterstadt1Reader reader = new Musterstadt1Reader();
                Musterstadt1Writer writer = new Musterstadt1Writer();
                reader.read(fileName);
                writer.write(fileName);
                break;
            case "musterstadt 2":
                Musterstadt2Reader reader2 = new Musterstadt2Reader();
                Musterstadt2Writer writer2 = new Musterstadt2Writer();
                reader2.read(fileName);
                writer2.write(fileName);
                break;
            default:
                LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't recognize hospital name: " + hospitalName);
        }

    }
}
