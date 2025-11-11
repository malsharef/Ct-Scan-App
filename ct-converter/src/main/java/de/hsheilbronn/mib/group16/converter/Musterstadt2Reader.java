package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Musterstadt2Reader implements Reader {
    public PatientData read(String file) {
        PatientData patient = PatientData.getInstance();
        try (Scanner scanner = new Scanner(new File(file));
             BufferedReader br = new BufferedReader(new FileReader(file))) {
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
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "Successfully read patient data from file: " + file);
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Could not read file: " + e.getMessage());
        }
        return patient;
    }
}
