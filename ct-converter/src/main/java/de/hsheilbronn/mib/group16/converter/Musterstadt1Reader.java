package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

public class Musterstadt1Reader implements Reader {
    public PatientData read(String file) {
        PatientData patient = PatientData.getInstance();
        try (BufferedReader txtReader = new BufferedReader(new FileReader(file + ".txt"))) {
            HeaderFormatter.readHeader(txtReader);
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
