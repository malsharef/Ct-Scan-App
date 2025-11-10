public interface DataHandler {
    PatientData read(String fileName);

    void write(PatientData data, String fileName);
}
