import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Patient extends User {
    private final List<MedicalRecord> medicalHistory = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();

    public Patient(String id, String username, String password) {
        super(id, username, password);
    }

    @Override
    public void showMenu(HealthcareSystem system, Scanner scanner) {
        while (true) {
            System.out.println("\nPatient Menu:");
            System.out.println("1. Book Appointment");
            System.out.println("2. Change Appointment");
            System.out.println("3. Cancel Appointment");
            System.out.println("4. View Records");
            System.out.println("5. Telemedicine Consultation");
            System.out.println("6. Make Payment");
            System.out.println("7. Logout");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> bookAppointment(system, scanner);
                case 2 -> changeAppointment(system, scanner);
                case 3 -> cancelAppointment(system, scanner);
                case 4 -> viewRecords();
                case 5 -> telemedicine(scanner);
                case 6 -> makePayment(system, scanner);
                case 7 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void bookAppointment(HealthcareSystem system, Scanner scanner) {
        System.out.print("Enter doctor username: ");
        String doctorUsername = scanner.nextLine();
        Doctor doctor = system.getDoctorByUsername(doctorUsername);
        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }

        System.out.println("Available slots: " + doctor.getAvailableSlots());
        System.out.print("Enter slot (yyyy-MM-dd HH:mm): ");
        String slotStr = scanner.nextLine();
        try {
            Date slot = new SimpleDateFormat("yyyy-MM-dd HH:mm").parse(slotStr);
            Appointment appointment = system.getAppointmentFactory().createAppointment("standard", "A" + (system.getAppointments().size() + 1), slot);
            if (doctor.reserveSlot(slot)) {
                appointment.setPayment(new Payment("PAY" + (system.getAppointments().size() + 1), 50.0));
                appointments.add(appointment);
                doctor.addToSchedule(appointment);
                system.addAppointment(appointment);
                System.out.println("Appointment booked.");
                appointment.reserveSlot(); 
            } else {
                System.out.println("Slot not available.");
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format.");
        }
    }

    private void changeAppointment(HealthcareSystem system, Scanner scanner) {
        System.out.println("Your appointments: " + appointments);
        System.out.print("Enter appointment ID to change: ");
        String appId = scanner.nextLine();
        Appointment app = findAppointment(appId);
        if (app != null) {
            System.out.println("Appointment changed (simulated).");
        } else {
            System.out.println("Appointment not found.");
        }
    }

    private void cancelAppointment(HealthcareSystem system, Scanner scanner) {
        System.out.print("Enter appointment ID: ");
        String appId = scanner.nextLine();
        Appointment app = findAppointment(appId);
        if (app != null) {
            app.cancel();
            appointments.remove(app);
            System.out.println("Appointment cancelled.");
        } else {
            System.out.println("Appointment not found.");
        }
    }

    private void viewRecords() {
        if (medicalHistory.isEmpty()) {
            System.out.println("No records.");
        } else {
            for (MedicalRecord rec : medicalHistory) {
                System.out.println(rec.getDetails());
            }
        }
    }

    private void telemedicine(Scanner scanner) {
        System.out.println("Starting telemedicine chat. Type 'exit' to end.");
        while (true) {
            System.out.print("You: ");
            String message = scanner.nextLine();
            if ("exit".equalsIgnoreCase(message)) break;
            System.out.println("Doctor: Received - " + message + " (simulated response)");
        }
    }

    private void makePayment(HealthcareSystem system, Scanner scanner) {
        System.out.print("Enter appointment ID for payment: ");
        String appId = scanner.nextLine();
        Appointment app = findAppointment(appId);
        if (app != null && app.getPayment() != null) {
            Payment payment = app.getPayment();
            System.out.println("Bill: $" + payment.getAmount());
            System.out.print("Enter payment amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();
            if (amount >= payment.getAmount()) {
                payment.process();
            } else {
                System.out.println("Partial payment not supported.");
            }
        } else {
            System.out.println("No payment due.");
        }
    }

    private Appointment findAppointment(String id) {
        for (Appointment app : appointments) {
            if (app.getId().equals(id)) return app;
        }
        return null;
    }

    public void addMedicalRecord(MedicalRecord record) {
        medicalHistory.add(record);
    }

    public List<MedicalRecord> getMedicalHistory() {
        return medicalHistory;
    }
}