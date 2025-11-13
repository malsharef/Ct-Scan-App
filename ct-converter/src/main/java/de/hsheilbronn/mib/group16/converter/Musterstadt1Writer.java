package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Musterstadt1Writer implements Writer {
    public void write(String file) {
        PatientData patient = PatientData.getInstance();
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
