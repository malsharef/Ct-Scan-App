import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

public class TxtBinToCtConverter implements DataConverter {
    public void convert(String inputTxtFileName, String inputBinFileName, String outputCtFileName) {
        if (!inputTxtFileName.endsWith(".ct") || !inputBinFileName.endsWith(".txt") || !outputCtFileName.endsWith(".bin")) {
            LoggerFactory.getLogger("console").printLog(LogState.WARN, "Wrong file format. \nPlease make sure the input files are in this order: \n 1. Input Text File (.txt) \n2. Input Bin File (.bin) \n3. Output CT File (.ct)");
            return;
        }
        PatientData patient = TxtDataHandler.getInstance().read(inputTxtFileName);
        BinDataHandler.getInstance().read(inputBinFileName);
        CtDataHandler.getInstance().write(patient, outputCtFileName);
    }
}
