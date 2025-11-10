import java.io.*;

public class CtToTxtBinConverter implements DataConverter {

    public void convert(String inputCtFileName, String outputTxtFileName, String outputBinFileName) {
        PatientData patient  = CtDataHandler.getInstance().read(inputCtFileName);
        TxtDataHandler.getInstance().write(patient, outputTxtFileName);
        BinDataHandler.getInstance().write(patient, outputBinFileName);
    }
}
