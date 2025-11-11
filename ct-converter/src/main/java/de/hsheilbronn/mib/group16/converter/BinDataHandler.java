package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

public class BinDataHandler implements DataHandler {
    private static BinDataHandler instance;

    private BinDataHandler() {
    }

    public static BinDataHandler getInstance() {
        if (instance == null) {
            instance = new BinDataHandler();
        }
        return instance;
    }

    public PatientData read(String file) {
        try (DataInputStream inputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file)))) {
            PatientData patient = PatientData.getInstance();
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
            LoggerFactory.getLogger("console").printLog(LogState.INFO, file + " successfully read.");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't read file: " + e.getMessage());
        }

        return PatientData.getInstance();
    }


    public void write(PatientData patient, String fileName) {
        if (!fileName.endsWith(".bin")) {
            LoggerFactory.getLogger("console").printLog(LogState.WARN, "File Name must end with .bin");
            return;
        }
        try (BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream(fileName))) {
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
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "File successfully written to: " + fileName);
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't write file: " + e.getMessage());
        }

    }
}

