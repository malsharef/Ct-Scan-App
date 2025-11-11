package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

public class CtToTxtBinConverter implements DataConverter {

    public void convert(String fileName) {
        if (fileName.endsWith(".ct") || fileName.endsWith(".txt") || fileName.endsWith(".bin")) {
            LoggerFactory.getLogger("console").printLog(LogState.WARN, "Wrong file format. \nPlease make sure you submit the file name WITHOUT the file ending.");
            return;
        }
        PatientData patient = CtDataHandler.getInstance().read(fileName + ".ct");
        TxtDataHandler.getInstance().write(patient, fileName+".txt");
        BinDataHandler.getInstance().write(patient, fileName+".bin");
    }
}
