package de.hsheilbronn.mib.group16.converter;

import de.hsheilbronn.mib.group16.api.Patient;

/**
 * Class that stores information from .ct, .txt and .bin files
 */
public class PatientData implements Patient {
    private String name;
    private String birthdate;
    private int weight;
    private int height;
    private String id;
    private String imageId;
    private int dimx;
    private int dimy;
    private int dimz;
    private short[][][] values;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        if (birthdate.isEmpty()) {
            throw new IllegalArgumentException("Birthdate cannot be empty");
        }
        this.birthdate = birthdate;
    }

    public int getWeight() {
        return weight;
    }

    /**
     * Sets weight.
     *
     * @param weight can't be less than or 0 or greater than 1000
     */
    public void setWeight(int weight) {
        if (weight <= 0 || weight > 1000) {
            throw new IllegalArgumentException("Weight must be between 0 and 1000kg.");
        }
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    /**
     * Sets height.
     *
     * @param height can't be less than or 0 or greater than 500
     */
    public void setHeight(int height) {
        if (height <= 0 || height > 500) {
            throw new IllegalArgumentException("Height must be between 0 and 500cm.");
        }
        this.height = height;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id.isEmpty()) {
            throw new IllegalArgumentException("Id cannot be empty");
        }
        this.id = id;
    }

    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public int getDimx() {
        return dimx;
    }

    public int getDimy() {
        return dimy;
    }

    public int getDimz() {
        return dimz;
    }

    /**
     * Sets dimensions
     * Dimensions can't be negative.
     */
    public void setDimensions(int x, int y, int z) {
        if (x <= 0 || y <= 0 || z <= 0) {
            throw new IllegalArgumentException("All dimensions must be larger than 0.");
        }
        this.dimx = x;
        this.dimy = y;
        this.dimz = z;
        this.values = new short[z][y][x];
    }

    public short[][][] getValues() {
        return values;
    }

    public void setValues(short[][][] values) {
        this.values = values;
    }

    public short getValue(int x, int y, int z) {
        return values[z][y][x];
    }

    /**
     * toString method that formats all PatientData information (without short array)
     *
     * @return returns formatted String
     */
    @Override
    public String toString() {
        return "name\t" + getName() + "\nbirth\t" + getBirthdate() + "\nweight\t" + getWeight() + "\nheight\t" + getHeight()
                + "\nIZ\t" + getId() + "\nimage\t" + getImageId() + "\nDATA\n" + getDimx() + "\n" + getDimy() + "\n" + getDimz();
    }
}
