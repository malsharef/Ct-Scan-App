import java.io.*;

public class TxtDataHandler implements DataHandler {
    public PatientData read(String file) {
        PatientData patient = new PatientData();
        try (BufferedReader txtReader = new BufferedReader(new FileReader(file))) {
            HeaderFormatter.readHeader(txtReader);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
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
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
