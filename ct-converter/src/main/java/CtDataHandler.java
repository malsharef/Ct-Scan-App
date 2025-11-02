import java.io.*;

public class CtDataHandler implements DataHandler {

    public PatientData read(String ctFile) {
        PatientData patient = PatientData.getInstance();
        try (FileInputStream fis = new FileInputStream(ctFile);
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fis));
             DataInputStream dataInputStream = new DataInputStream(fis)
        ) {
            HeaderFormatter.readHeader(bufferedReader);
            ImageFormatter.readImage(dataInputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return patient;
    }


    public void write(PatientData patient, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(patient.toString());
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (DataOutputStream outputStream = new DataOutputStream(new FileOutputStream(fileName, true))) {
            ImageFormatter.writeImage(outputStream, patient);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
