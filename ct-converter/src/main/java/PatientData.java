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
        this.dimx = dimx;
    }

    public int getDimy() {
        return dimy;
    }

    public void setDimy(int dimy) {
        this.dimy = dimy;
    }

    public int getDimz() {
        return dimz;
    }

    public void setDimz(int dimz) {
        this.dimz = dimz;
    }

    @Override
    public String toString() {
        return "name\t" + name + "\ndate\t" + birthdate + "\nweight\t" + weight + "\nheight\t" + height
                + "\nIZ\t" + id + "\nimage\t" + imageId + "\nDATA\n" + dimx + "\n" + dimy + "\n" + dimz;
    }
}
