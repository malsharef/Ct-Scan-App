package de.hsheilbronn.mib.group16.converter;

public interface DataHandler {
    PatientData read(String fileName);

    void write(PatientData data, String fileName);
}
