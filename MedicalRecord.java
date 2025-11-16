public class MedicalRecord {
    private String id;
    private String details;

    public MedicalRecord(String id, String details) {
        this.id = id;
        this.details = details;
    }

    public void update(String newDetails) {
        this.details = newDetails;
        System.out.println("Medical record updated: " + id);
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getDetails() {
        return details;
    }
}