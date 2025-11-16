import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Doctor extends User {
    private String specialty;
    private final List<Appointment> schedule = new ArrayList<>();
    private final List<Date> availableSlots = new ArrayList<>(); // Sample slots
    private final Lock slotLock = new ReentrantLock();

    public Doctor(String id, String username, String password, String specialty) {
        super(id, username, password);
        this.specialty = specialty;
        // Add sample slots
        try {
            availableSlots.add(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2025-11-04 10:00"));
            availableSlots.add(new SimpleDateFormat("yyyy-MM-dd HH:mm").parse("2025-11-04 11:00"));
        } catch (ParseException e) {}
    }

    @Override
    public void showMenu(HealthcareSystem system, Scanner scanner) {
        while (true) {
            System.out.println("\nDoctor Menu:");
            System.out.println("1. View Appointments");
            System.out.println("2. Update Records");
            System.out.println("3. Prescribe Medication");
            System.out.println("4. Telemedicine Consultation");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> viewAppointments();
                case 2 -> updateRecords(system, scanner);
                case 3 -> prescribeMedication(system, scanner);
                case 4 -> telemedicine(scanner);
                case 5 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void viewAppointments() {
        if (schedule.isEmpty()) {
            System.out.println("No appointments.");
        } else {
            for (Appointment app : schedule) {
                System.out.println("ID: " + app.getId() + ", Date: " + app.getDate());
            }
        }
    }

    private void updateRecords(HealthcareSystem system, Scanner scanner) {
        System.out.print("Enter patient username: ");
        String patientUsername = scanner.nextLine();
        Patient patient = system.getPatientByUsername(patientUsername);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.print("Enter record details: ");
        String details = scanner.nextLine();
        MedicalRecord record = new MedicalRecord("MR" + (patient.getMedicalHistory().size() + 1), details);
        patient.addMedicalRecord(record);
        System.out.println("Record updated.");
    }

    private void prescribeMedication(HealthcareSystem system, Scanner scanner) {
        System.out.print("Enter patient username: ");
        String patientUsername = scanner.nextLine();
        Patient patient = system.getPatientByUsername(patientUsername);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.print("Enter medication: ");
        String med = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int qty = scanner.nextInt();
        scanner.nextLine();
        Prescription prescription = new Prescription("PR" + (system.getPrescriptions().size() + 1), med, qty, system.getInventory());
        if (prescription.checkInventory()) {
            system.addPrescription(prescription);
            // Find appointment or simulate
            System.out.println("Prescription issued.");
            if (system.getInventory().getItems().getOrDefault(med, 0) < 10) {
                system.notifyAdmin("Low stock for " + med);
            }
        } else {
            System.out.println("Insufficient stock.");
        }
    }

    private void telemedicine(Scanner scanner) {
        System.out.println("Starting telemedicine chat. Type 'exit' to end.");
        while (true) {
            System.out.print("You: ");
            String message = scanner.nextLine();
            if ("exit".equalsIgnoreCase(message)) break;
            System.out.println("Patient: Received - " + message + " (simulated response)");
        }
    }

    public boolean reserveSlot(Date slot) {
        slotLock.lock();
        try {
            if (availableSlots.contains(slot)) {
                availableSlots.remove(slot);
                return true;
            }
            return false;
        } finally {
            slotLock.unlock();
        }
    }

    public void releaseSlot(Date slot) {
        slotLock.lock();
        try {
            availableSlots.add(slot);
        } finally {
            slotLock.unlock();
        }
    }

    public String getAvailableSlots() {
        return availableSlots.toString();
    }

    public void addToSchedule(Appointment appointment) {
        schedule.add(appointment);
    }

    public List<Appointment> getSchedule() {
        return schedule;
    }

    public String getSpecialty() {
        return specialty;
    }
}