package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.PatientData;

/**
 * interface for the de.hsheilbronn.mib.group16.converter.Reader classes of different hospitals.
 */
public interface Reader {
    /**
     * Method that enables reading a file and storing it in an object of {@link PatientData}
     *
     * @param fileName file to be read WITHOUT file ending
     * @return instance of {@link PatientData} that contains information of file
     */
    PatientData read(String fileName);
}
