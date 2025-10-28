import java.io.*;

public class CtToTxtBinConverter implements DataConverter {
    public static final String txtFile = "DataViewer.txt";
    public static final String binFile = "DataViewer.bin";

    public void convert(String ctFile) {
        try (
                BufferedReader ctReader = new BufferedReader(new FileReader(ctFile));
                BufferedWriter txtWriter = new BufferedWriter(new FileWriter(txtFile));
                DataOutputStream binWriter = new DataOutputStream(new FileOutputStream(binFile))
        ) {
            String line;
            int lineCount = 0;

            while ((line = ctReader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue; // leere Zeilen überspringen

                if (lineCount < 10) {
                    // Erste 10 Zeilen -> Textdatei
                    txtWriter.write(line);
                    txtWriter.newLine();
                } else {
                    // Ab Zeile 11 -> Binärdatei
                    String[] parts = line.split("\\s+");
                    for (String s : parts) {
                        if (s.isEmpty()){
                            continue;
                        }
                        short value = Short.parseShort(s);
                        binWriter.writeShort(value);
                    }
                }

                lineCount++;
            }

            System.out.println("Successfully converted .ct file in .txt and .bin file.");
        } catch (IOException e) {
            System.out.println("Couldn't convert file: " + e.getMessage());
        }
    }
}
