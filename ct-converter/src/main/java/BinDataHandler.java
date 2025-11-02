import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

public class BinDataHandler implements DataHandler {
    public PatientData read(String file) {
        PatientData patient = PatientData.getInstance();
       // new TxtDataHandler().read("ct-converter/src/main/resources/dataViewer2.txt");
        try (DataInputStream inputStream = new DataInputStream(new FileInputStream(file))) {
            ImageFormatter.readImage(inputStream);

        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't read file: " +e.getMessage());
        }

        return patient;
    }


    public void write(PatientData patient, String fileName) {
        if (!fileName.endsWith(".bin")) {
            System.out.println("To use BinDataHandler, the file must end with .bin");
            return;
        }
        try (DataOutputStream outputStream = new DataOutputStream(new FileOutputStream(fileName))) {
            ImageFormatter.writeImage(outputStream, patient);
        }  catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't write file: " + e.getMessage());
        }

    }
}

