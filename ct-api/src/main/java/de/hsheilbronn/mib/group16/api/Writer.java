package de.hsheilbronn.mib.group16.api;

/**
 * interface for the de.hsheilbronn.mib.group16.api.Writer classes of different hospitals
 */
public interface Writer {
    /**
     * Writes a file using the information from a {@link Patient} object
     *
     * @param patient instance of {@link Patient} containing all information for the file
     * @param file    name of the file to be written
     */
    void write(Patient patient, String file);
}
