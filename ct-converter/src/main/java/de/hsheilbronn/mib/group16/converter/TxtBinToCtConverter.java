package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.logger.LogState;
import de.hsheilbronn.mib.group16.logger.LoggerFactory;

public class TxtBinToCtConverter implements DataConverter {
    public void convert(String fileName) {
        if (fileName.endsWith(".txt") || fileName.endsWith(".bin") || fileName.endsWith(".ct")) {
            LoggerFactory.getLogger("console").printLog(LogState.WARN, "Wrong file format. \nPlease make sure you submit the file name WITHOUT the file ending.");
            return;
        }
        PatientData patient = TxtDataHandler.getInstance().read(fileName+".txt");
        BinDataHandler.getInstance().read(fileName+".bin");
        CtDataHandler.getInstance().write(patient, fileName+".ct");
    }
}
