package de.hsheilbronn.mib.group16.converter;

public interface DataConverter {
    /**
     * Method that enables converting data formats (.ct -> .txt & .bin and vice versa)
     * Classes that implement this method should specify the file ending of each file and declare whether it is an input or output file name
     *
     * @param fileName WITHOUT file ending!
     */
    void convert(String fileName);
}
