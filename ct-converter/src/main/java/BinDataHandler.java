import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

public class BinDataHandler implements DataHandler {
    public PatientData read(String file) {
        try (DataInputStream inputStream = new DataInputStream(new FileInputStream(file))) {
            ImageFormatter.readImage(inputStream);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, file + " successfully read.");
        } catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't read file: " +e.getMessage());
        }

        return PatientData.getInstance();
    }


    public void write(PatientData patient, String fileName) {
        if (!fileName.endsWith(".bin")) {
            LoggerFactory.getLogger("console").printLog(LogState.WARN, "File Name must end with .bin");
            return;
        }
        try (BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream(fileName))) {
            ImageFormatter.writeImage(outputStream, patient);
            LoggerFactory.getLogger("console").printLog(LogState.INFO, "File successfully written to: " + fileName);
        }  catch (IOException e) {
            LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Couldn't write file: " + e.getMessage());
        }

    }
}

