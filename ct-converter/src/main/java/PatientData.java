public class PatientData {
    private String name;
    private String birthdate;
    private int weight;
    private int height;
    private String id;
    private String imageId;

    private int dimx;
    private int dimy;
    private int dimz;

    private short[] values;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        if (weight < 0 || weight > 1000) {
            throw new IllegalArgumentException("Weight must be between 0 and 1000kg.");
        }
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (height < 0 || height > 500) {
            throw new IllegalArgumentException("Height must be between 0 and 500cm.");
        }
        this.height = height;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public void setDimx(int dimx) {
        if (dimx < 0) {
            throw new IllegalArgumentException("Dimx must be greater than zero.");
        }
        this.dimx = dimx;
    }

    public int getDimy() {
        return dimy;
    }

    public void setDimy(int dimy) {
        if (dimy < 0) {
            throw new IllegalArgumentException("Dimy must be greater than zero.");
        }
        this.dimy = dimy;
    }

    public int getDimz() {
        return dimz;
    }

    public void setDimz(int dimz) {
        if (dimz < 0) {
            throw new IllegalArgumentException("Dimz must be greater than zero.");
        }
        this.dimz = dimz;
    }

    public short[] getValues() {
        return values;
    }

    public void setValues(short[] values) {
        this.values = values;
    }

    @Override
    public String toString() {
        return "name\t" + getName() + "\ndate\t" + getBirthdate() + "\nweight\t" + getWeight() + "\nheight\t" + getHeight()
                + "\nIZ\t" + getId() + "\nimage\t" + getImageId() + "\nDATA\n" + getDimx() + "\n" + getDimy() + "\n" + getDimz();
    }
}
