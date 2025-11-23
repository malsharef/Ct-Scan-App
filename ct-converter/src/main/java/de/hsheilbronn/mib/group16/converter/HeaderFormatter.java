package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.PatientData;
import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

/**
 * Class that formats the header part of the .ct and .txt files (main patient data)
 */
public class HeaderFormatter {
    /**
     * Private Constructor so {@link HeaderFormatter} can't be instantiated
     */
    private HeaderFormatter() {
    }

    /**
     * Reads header using a switch statement.
     * If the file contains more information than specified, it prints a warn statement
     *
     * @param patient instance of {@link PatientData} to store information in
     * @param reader  instance of BufferedReader
     * @return the patient data stored in a {@link PatientData} object
     * @throws IOException if anything goes wrong while reading
     */
    public static PatientData readHeader(BufferedReader reader, PatientData patient) throws IOException {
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
                    LoggerFactory.getLogger("console").printLog(LogState.ERROR, "Coudln't find key: " + key);
                    break;
                }
            }
        }
        return patient;
    }

    /**
     * Writes Header using {@link PatientData#toString()}
     *
     * @param writer  instance of BufferedWriter
     * @param patient instance of PatientData (where data is stored in)
     * @throws IOException in case anything goes wrong while writing
     */
    public static void writeHeader(BufferedWriter writer, PatientData patient) throws IOException {
        writer.write(patient.toString());
    }
}
