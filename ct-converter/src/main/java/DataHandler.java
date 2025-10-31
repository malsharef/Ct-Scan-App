public interface DataHandler {
    public PatientData read(String file);
    public void write(PatientData data);
}
