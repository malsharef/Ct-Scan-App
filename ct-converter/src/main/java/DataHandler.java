public interface DataHandler {
    public PatientData read(String fileName);
    public void write(PatientData data, String fileName);
}
