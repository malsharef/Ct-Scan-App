package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.PatientData;

/**
 * interface for the de.hsheilbronn.mib.group16.converter.Writer classes of different hospitals
 */
public interface Writer {
    /**
     * Writes a file using the information from a {@link PatientData} object
     *
     * @param patient instance of {@link PatientData} containing all information for the file
     * @param file    name of the file to be written
     */
    void write(PatientData patient, String file);
}
