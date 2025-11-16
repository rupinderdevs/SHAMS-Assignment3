public class Prescription {
    private String id;
    private String medication;
    private int quantity;
    private Inventory inventory;

    public Prescription(String id, String medication, int quantity, Inventory inventory) {
        this.id = id;
        this.medication = medication;
        this.quantity = quantity;
        this.inventory = inventory;
    }

    public boolean checkInventory() {
        return inventory.reserve(medication, quantity);
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getMedication() {
        return medication;
    }

    public int getQuantity() {
        return quantity;
    }
}