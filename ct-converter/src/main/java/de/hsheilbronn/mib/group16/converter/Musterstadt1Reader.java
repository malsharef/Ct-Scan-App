package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.PatientData;
import de.hsheilbronn.mib.group16.api.Reader;
import de.hsheilbronn.mib.group16.api.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

/**
 * Class that reads data formats of Musterstadt 1 hospital (.txt and .bin files)
 */
public class Musterstadt1Reader implements Reader {
    private static Musterstadt1Reader instance;

    /**
     * Private constructor to make sure there is only one instance of {@link Musterstadt1Reader}
     */
    private Musterstadt1Reader() {
    }

    /**
     * Manages instance of {@link Musterstadt1Reader}
     * If instance hasn't been created yet, it creates it
     *
     * @return instance of {@link Musterstadt1Reader}
     */
    public static Musterstadt1Reader getInstance() {
        if (instance == null) {
            instance = new Musterstadt1Reader();
        }
        return instance;
    }

    /**
     * Method that reads file and stores the information in a {@link PatientData} object
     *
     * @param file file to be read WITHOUT file ending
     * @return instance of {@link PatientData} containing information from files
     */
    public PatientData read(String file) {
        PatientData patient = new PatientData();
        try (BufferedReader txtReader = new BufferedReader(new FileReader(file + ".txt"))) {
            HeaderFormatter.readHeader(txtReader, patient);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, file + ".txt successfully read.");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't read file: " + e.getMessage());
        }
        try (DataInputStream inputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file + ".bin")))) {
            int dimz = patient.getDimz();
            int dimy = patient.getDimy();
            int dimx = patient.getDimx();

            short[][][] values = new short[dimz][dimy][dimx];

            for (int z = 0; z < dimz; z++) {
                for (int y = 0; y < dimy; y++) {
                    for (int x = 0; x < dimx; x++) {
                        values[z][y][x] = inputStream.readShort();
                    }
                }
            }

            patient.setValues(values);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, file + ".bin successfully read.");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't read file: " + e.getMessage());
        }

        return patient;
    }
}
