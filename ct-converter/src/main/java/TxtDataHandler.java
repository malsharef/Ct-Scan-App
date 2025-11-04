import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

public class TxtDataHandler implements DataHandler {
    public PatientData read(String file) {
        PatientData patient = PatientData.getInstance();
        try (BufferedReader txtReader = new BufferedReader(new FileReader(file))) {
            HeaderFormatter.readHeader(txtReader);
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't read file: " + e.getMessage());
        }
        return patient;
    }

    public void write(PatientData patient, String fileName) {
        if (!fileName.endsWith(".txt")) {
            System.out.println("To use TxtDataHandler, the file must end with .txt");
            return;
        }
        try (BufferedWriter txtWriter = new BufferedWriter(new FileWriter(fileName))) {
            HeaderFormatter.writeHeader(txtWriter, patient);
        }  catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't write file: " + e.getMessage());
        }
    }
}
