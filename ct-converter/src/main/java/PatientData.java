public class PatientData {
    private String name;
    private String birthdate;
    private int weight;
    private int height;
    private String id;
    private String imageId;

    public PatientData(String name, String birthdate, int weight, int height, String id, String imageId) {
        this.name = name;
        this.birthdate = birthdate;
        if (weight < 0 || weight > 1000) {
            throw new IllegalArgumentException("Weight must be between 0 and 1000kg.");
        }
        if (height < 0 || height > 500) {
            throw new IllegalArgumentException("Height must be between 0 and 500cm.");
        }
        this.id = id;
        this.imageId = imageId;
    }
}
