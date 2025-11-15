package de.hsheilbronn.mib.group16.converter;

/**
 * interface for {@link DefaultConverter}
 */
public interface Converter {
    /**
     * Converts files from one format to another
     * Formats are specified by hospital names
     *
     * @param hospitalName needed to know in which format to convert file
     * @param fileName     file name WITHOUT file ending
     */
    void convert(String hospitalName, String fileName);
}
