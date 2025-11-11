package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;
import java.util.Scanner;

public class CtDataHandler implements DataHandler {
    private static CtDataHandler instance;

    private CtDataHandler() {
    }

    public static CtDataHandler getInstance() {
        if (instance == null) {
            instance = new CtDataHandler();
        }
        return instance;
    }

    public PatientData read(String ctFile) {
        PatientData patient = PatientData.getInstance();
        try (Scanner scanner = new Scanner(new File(ctFile));
             BufferedReader br = new BufferedReader(new FileReader(ctFile))) {
            HeaderFormatter.readHeader(br);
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
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully read patient data from file: " + ctFile);
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Could not read file: " + e.getMessage());
        }
        return patient;
    }


    public void write(PatientData patient, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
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
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "File successfully written to: " + fileName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
