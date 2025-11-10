public class TxtBinToCtConverter implements DataConverter {
    public void convert(String inputTxtFileName, String inputBinFileName, String outputCtFileName) {
        PatientData patient = TxtDataHandler.getInstance().read(inputTxtFileName);
        BinDataHandler.getInstance().read(inputBinFileName);
        CtDataHandler.getInstance().write(patient, outputCtFileName);
    }
}
