package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.PatientData;
import de.hsheilbronn.mib.group16.api.Writer;
import de.hsheilbronn.mib.group16.api.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Class that writes a file in Musterstadt 1 format (.ct).
 */
public class Musterstadt1Writer implements Writer {
    private static Musterstadt1Writer instance;

    /**
     * Private constructor to make sure there is only one instance of {@link Musterstadt1Writer}
     */
    private Musterstadt1Writer() {
    }

    /**
     * Manages instance of {@link Musterstadt1Writer}
     * If instance hasn't been created yet, it creates it
     *
     * @return instance of {@link Musterstadt1Writer}
     */
    public static Musterstadt1Writer getInstance() {
        if (instance == null) {
            instance = new Musterstadt1Writer();
        }
        return instance;
    }

    /**
     * Method that writes a .ct file using the information from a {@link PatientData} object
     *
     * @param file name of the file that is going to be written WITHOUT any ending
     */
    public void write(PatientData patient, String file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file + ".ct"))) {
            writer.write(patient.toString());
            writer.newLine();
            short[][][] values = patient.getValues();
            int dimz = patient.getDimz();
            int dimy = patient.getDimy();
            int dimx = patient.getDimx();

            for (int z = 0; z < dimz; z++) {
                for (int y = 0; y < dimy; y++) {
                    for (int x = 0; x < dimx; x++) {
                        writer.write(Short.toString(values[z][y][x]));
                        writer.write(" ");
                    }
                    writer.newLine();
                }
                writer.newLine();
            }
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "File successfully written to: " + file + ".ct");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't write file: " + e.getMessage());
        }
    }
}

