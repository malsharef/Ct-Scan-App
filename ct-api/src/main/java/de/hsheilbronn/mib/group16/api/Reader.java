package de.hsheilbronn.mib.group16.api;

/**
 * interface for the de.hsheilbronn.mib.group16.api.Reader classes of different hospitals.
 */
public interface Reader {
    /**
     * Method that enables reading a file and storing it in an object of {@link Patient}
     *
     * @param fileName file to be read WITHOUT file ending
     * @return instance of {@link Patient} that contains information of file
     */
    Patient read(String fileName);
}
