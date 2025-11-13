package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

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
    public PatientData read(String file) {
        PatientData patient = new PatientData();
        try (Scanner scanner = new Scanner(new File(file + ".ct"));
             BufferedReader br = new BufferedReader(new FileReader(file + ".ct"))) {
            HeaderFormatter.readHeader(br, patient);
            int dimx = patient.getDimx();
            int dimy = patient.getDimy();
            int dimz = patient.getDimz();

            short[][][] values = new short[dimz][dimy][dimx];

            for (int z = 0; z < dimz; z++) {
                for (int y = 0; y < dimy; y++) {
                    for (int x = 0; x < dimx; x++) {
                        if (scanner.hasNextShort()) {
                            values[z][y][x] = scanner.nextShort();
                        }
                    }
                }
            }
            patient.setValues(values);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully read patient data from file: " + file + ".ct");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Could not read file: " + e.getMessage());
        }
        return patient;
    }
}
