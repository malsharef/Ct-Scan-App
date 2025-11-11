package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

public class TxtDataHandler implements DataHandler {
    private static TxtDataHandler instance;

    private TxtDataHandler() {
    }

    public static TxtDataHandler getInstance() {
        if (instance == null) {
            instance = new TxtDataHandler();
        }
        return instance;
    }

    public PatientData read(String file) {
        PatientData patient = PatientData.getInstance();
        try (BufferedReader txtReader = new BufferedReader(new FileReader(file))) {
            HeaderFormatter.readHeader(txtReader);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, file + " successfully read.");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't read file: " + e.getMessage());
        }
        return patient;
    }

    public void write(PatientData patient, String fileName) {
        if (!fileName.endsWith(".txt")) {
            LoggerFactory.getLogger("console").printLog(LogState.WARN, "File must end with .txt");
            return;
        }
        try (BufferedWriter txtWriter = new BufferedWriter(new FileWriter(fileName))) {
            HeaderFormatter.writeHeader(txtWriter, patient);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "File successfully written to: " + fileName);
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't write file: " + e.getMessage());
        }
    }
}
