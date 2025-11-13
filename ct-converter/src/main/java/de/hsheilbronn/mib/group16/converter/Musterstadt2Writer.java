package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

/**
 * Class that writes a file in Musterstadt 1 format (.txt and .bin).
 */
public class Musterstadt2Writer implements Writer {
    /**
     * Method that writes a .txt and .bin file using the information from a {@link PatientData} object
     * @param file name of the file that is going to be written WITHOUT any ending
     */
    public void write(PatientData patient, String file) {
        try (BufferedWriter txtWriter = new BufferedWriter(new FileWriter(file + ".txt"))) {
            HeaderFormatter.writeHeader(txtWriter, patient);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "File successfully written to: " + file + ".txt");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't write file: " + e.getMessage());
        }
        try (BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream(file + ".bin"))) {
            short[][][] values = patient.getValues();
            int dimz = patient.getDimz();
            int dimy = patient.getDimy();
            int dimx = patient.getDimx();

            for (int z = 0; z < dimz; z++) {
                for (int y = 0; y < dimy; y++) {
                    for (int x = 0; x < dimx; x++) {
                        outputStream.write(values[z][y][x]);
                    }
                }
            }
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "File successfully written to: " + file + ".bin");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't write file: " + e.getMessage());
        }
    }
}
