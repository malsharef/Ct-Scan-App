import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

import java.io.*;

public class CtToTxtBinConverter implements DataConverter {

    public void convert(String inputCtFileName, String outputTxtFileName, String outputBinFileName) {
        if (!inputCtFileName.endsWith(".ct") || !outputTxtFileName.endsWith(".txt") || !outputBinFileName.endsWith(".bin")) {
            LoggerFactory.getLogger("console").printLog(LogState.WARN, "Wrong file format. \nPlease make sure the input files are in this order: \n 1. Input CT File (.ct) \n2. Output Text File (.txt) \n3. Output Bin File (.bin)");
            return;
        }
        PatientData patient  = CtDataHandler.getInstance().read(inputCtFileName);
        TxtDataHandler.getInstance().write(patient, outputTxtFileName);
        BinDataHandler.getInstance().write(patient, outputBinFileName);
    }
}
