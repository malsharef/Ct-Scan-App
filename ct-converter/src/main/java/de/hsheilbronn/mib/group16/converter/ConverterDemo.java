package de.hsheilbronn.mib.group16.converter;

/**
 * Demo class to test the converter
 */
public class ConverterDemo {
    public static void main(String[] args) {
        // Convert .ct to .txt and .bin (.ct file must be in resources folder)
        DefaultConverter.getInstance().convert("Musterstadt 2", "ct-converter/src/main/resources/dataViewer2");

        // Convert .txt and .bin to .ct (.bin & .txt files must be in resources folder)
        //DefaultConverter.getInstance().convert("Musterstadt 1", "ct-converter/src/main/resources/dataViewer2");
    }
}
