package de.hsheilbronn.mib.group16.converter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class HeaderFormatter {
    /**
     * Private Constructor so de.hsheilbronn.mib.group16.logger.HeaderFormatter can't be instantiated
     */
    private HeaderFormatter() {
    }

    public static PatientData readHeader(BufferedReader reader) throws IOException {
        PatientData patient = PatientData.getInstance();

        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }

            if (line.equals("DATA")) {
                int x = Integer.parseInt(reader.readLine());
                int y = Integer.parseInt(reader.readLine());
                int z = Integer.parseInt(reader.readLine());
                patient.setDimensions(x, y, z);
                break; // Stop while loop after reading all 3 dimension values
            }

            String[] data = line.split("\t");

            String key = data[0].trim();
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
        return patient;
    }

    public static void writeHeader(BufferedWriter writer, PatientData patient) throws IOException {
        writer.write(patient.toString());
    }
}
