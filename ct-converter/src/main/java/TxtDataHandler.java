import java.io.*;

public class TxtDataHandler implements DataHandler {
    public PatientData read(String file) {
        PatientData patient = new PatientData();
        try (BufferedReader txtReader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = txtReader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                if (line.equals("DATA")) {
                    patient.setDimx(Integer.parseInt(txtReader.readLine()));
                    patient.setDimy(Integer.parseInt(txtReader.readLine()));
                    patient.setDimz(Integer.parseInt(txtReader.readLine()));
                }

                String[] data = line.split("\t");

                String key  = data[0].trim();
                String value = data[1].trim();

                switch (key.toLowerCase()) {
                    case "name": {
                        patient.setName(value);
                        break;
                    }
                    case "birth": {
                        patient.setBirthdate(value);
                        break;
                    }
                    case "weight": {
                        patient.setWeight(Integer.parseInt(value));
                        break;
                    }
                    case "height": {
                        patient.setHeight(Integer.parseInt(value));
                        break;
                    }
                    case "iz": {
                        patient.setId(value);
                        break;
                    }
                    case "image": {
                        patient.setImageId(value);
                        break;
                    }
                    default: {
                        System.out.println("Couldn't find key: " + key);
                        break;
                    }
                }
            }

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
            txtWriter.write(patient.toString());
        }  catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
