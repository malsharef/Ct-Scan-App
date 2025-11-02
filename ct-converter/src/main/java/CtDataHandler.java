import java.io.*;

public class CtDataHandler implements DataHandler {

    public PatientData read(String ctFile) {
        PatientData patient = PatientData.getInstance();
        try (FileInputStream fis = new FileInputStream(ctFile);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fis));
        DataInputStream dataInputStream = new DataInputStream(fis)
        ) {
            HeaderFormatter.readHeader(bufferedReader);
           // ImageFormatter.readImage(dataInputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return patient;
    }





    public void write(PatientData data, String fileName) {

    }


}
