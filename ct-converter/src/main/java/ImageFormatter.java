import java.io.*;

public class ImageFormatter {
    private ImageFormatter() {

    }

    public static void readImage(DataInputStream inputStream) throws IOException {
       PatientData patient =  PatientData.getInstance();
        int dimz = patient.getDimz();
        int dimy = patient.getDimy();
        int dimx = patient.getDimx();

        short[][][] values = new short[dimz][dimy][dimx];

        for (int z = 0; z < dimz; z++) {
            for (int y = 0; y < dimy; y++) {
                for (int x = 0; x < dimx; x++) {
                    values[z][y][x] = inputStream.readShort();
                }
            }
        }

        patient.setValues(values);
    }



    public static void writeImage(DataOutputStream outputStream, PatientData patient) throws IOException {
        short[][][] values = patient.getValues();
        int dimz = patient.getDimz();
        int dimy = patient.getDimy();
        int dimx = patient.getDimx();

        for (int z = 0; z < dimz; z++) {
            for (int y = 0; y < dimy; y++) {
                for (int x = 0; x < dimx; x++) {
                    outputStream.writeShort(values[z][y][x]);
                }
            }
        }

    }

}

