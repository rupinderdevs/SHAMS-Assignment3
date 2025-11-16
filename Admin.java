import java.util.Scanner;
public class Admin extends User {
public Admin(String id, String username, String password) {
super(id, username, password);
}
@Override
public void showMenu(HealthcareSystem system, Scanner scanner) {
while (true) {
System.out.println("\nAdmin Menu:");
System.out.println("1. Generate Reports");
System.out.println("2. Manage Inventory");
System.out.println("3. Create New User (Patient/Doctor)");
System.out.println("4. Logout");
System.out.print("Choose option: ");
int choice = scanner.nextInt();
scanner.nextLine();
switch (choice) {
case 1 -> generateReports(system);
case 2 -> manageInventory(system, scanner);
case 3 -> createNewUser(system, scanner);
case 4 -> { return; }
default -> System.out.println("Invalid option.");
}
}
}
private void generateReports(HealthcareSystem system) {
System.out.println("Appointments: " + system.getAppointments().size());
System.out.println("Concurrency metrics: Simulated active threads - 2");
}
private void manageInventory(HealthcareSystem system, Scanner scanner) {
System.out.print("Enter medication: ");
String med = scanner.nextLine();
System.out.print("Enter quantity to add: ");
int qty = scanner.nextInt();
scanner.nextLine();
system.getInventory().addStock(med, qty);
System.out.println("Inventory updated.");
}
private void createNewUser(HealthcareSystem system, Scanner scanner) {
System.out.print("Enter role (patient/doctor): ");
String role = scanner.nextLine().toLowerCase();
if ("admin".equals(role)) {
System.out.println("Admin creation not allowed.");
return;
}
System.out.print("Enter username: ");
String username = scanner.nextLine();
System.out.print("Enter password: ");
String password = scanner.nextLine();
System.out.print("Enter ID (e.g., P002): ");
String id = scanner.nextLine();
switch (role) {
case "patient" -> {
Patient newPatient = new Patient(id, username, password);
system.addPatient(username, newPatient);
System.out.println("Patient created: " + username);
}
case "doctor" -> {
System.out.print("Enter specialty: ");
String specialty = scanner.nextLine();
Doctor newDoctor = new Doctor(id, username, password, specialty);
system.addDoctor(username, newDoctor);
System.out.println("Doctor created: " + username);
}
default -> System.out.println("Invalid role.");
}
}
}