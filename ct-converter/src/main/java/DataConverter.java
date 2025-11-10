public interface DataConverter {
    /**
     * Method that enables converting data formats (.ct -> .txt & .bin and vice versa)
     * Classes that implement this method should specify the file ending of each file and declare whether it is an input or output file name
     *
     * @param file1 first file name, either .ct, .txt or .bin
     * @param file2 second file name, either .ct, .txt or .bin
     * @param file3 third file name, either .ct, .txt or .bin
     */
    void convert(String file1, String file2, String file3);
}
