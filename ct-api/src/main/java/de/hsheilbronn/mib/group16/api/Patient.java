package de.hsheilbronn.mib.group16.api;


/**
 * Represents PatientData, holding Data of Patient
 * Used to avoid maven circular dependency
 */
public interface Patient {

    public String getName();

    public void setName(String name);

    public String getBirthdate();

    public void setBirthdate(String birthdate);

    public int getWeight();

    public void setWeight(int weight);

    public int getHeight();

    public void setHeight(int height);

    public String getId();

    public void setId(String id);

    public String getImageId();

    public void setImageId(String imageId);

    public int getDimx();

    public int getDimy();

    public int getDimz();

    public void setDimensions(int x, int y, int z);

    public short[][][] getValues();

    public void setValues(short[][][] values);

    public String toString();
}
