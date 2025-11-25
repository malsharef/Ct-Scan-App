package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.PatientData;
import de.hsheilbronn.mib.group16.api.Reader;
import de.hsheilbronn.mib.group16.api.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Class that reads data formats of Musterstadt 2 hospital (.ct files)
 */
public class Musterstadt2Reader implements Reader {
    private static Musterstadt2Reader instance;

    /**
     * Private constructor to make sure there is only one instance of {@link Musterstadt2Reader}
     */
    private Musterstadt2Reader() {
    }

    /**
     * Manages instance of {@link Musterstadt2Reader}
     * If instance hasn't been created yet, it creates it
     *
     * @return instance of {@link Musterstadt2Reader}
     */
    public static Musterstadt2Reader getInstance() {
        if (instance == null) {
            instance = new Musterstadt2Reader();
        }
        return instance;
    }


    /**
     * Method that reads file and stores the information in a {@link PatientData} object
     *
     * @param file file to be read WITHOUT file ending
     * @return instance of {@link PatientData} containing information from file
     */
    @Override
    public PatientData read(String file) {
        PatientData patient = new PatientData();

        try (BufferedReader reader = new BufferedReader(new FileReader(file + ".ct"))) {
            HeaderFormatter.readHeader(reader, patient);

            int dimz = patient.getDimz();
            int dimy = patient.getDimy();
            int dimx = patient.getDimx();

            short[][][] values = new short[dimz][dimy][dimx];

            for (int z = 0; z < dimz; z++) {
                for (int y = 0; y < dimy; y++) {
                    String line = reader.readLine();
                    String[] tokens = line.split(" ");
                    for (int x = 0; x < dimx; x++) {
                        values[z][y][x] = Short.parseShort(tokens[x]);
                    }
                }
                reader.readLine();
            }

            patient.setValues(values);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, file + ".ct successfully read.");

        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't read .ct file: " + e.getMessage());
        }

        return patient;
    }
}

