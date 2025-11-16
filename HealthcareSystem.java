import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
public class HealthcareSystem {
private final Map<String, Patient> patients = new HashMap<>();
private final Map<String, Doctor> doctors = new HashMap<>();
private final Map<String, Admin> admins = new HashMap<>();
private final List<Appointment> appointments = new ArrayList<>();
private final List<Prescription> prescriptions = new ArrayList<>();
private final Inventory inventory = new Inventory();
private final AppointmentFactory appointmentFactory = new AppointmentFactory();
public HealthcareSystem() {
// admins hardcoded
admins.put("admin1", new Admin("A001", "admin1", "pass"));
// Initial patients and doctors
patients.put("patient1", new Patient("P001", "patient1", "pass"));
doctors.put("doctor1", new Doctor("D001", "doctor1", "pass", "General"));
}
public User login(String username, String password, Scanner scanner) {
if (patients.containsKey(username)) {
Patient patient = patients.get(username);
if (patient.authenticate(password, scanner)) {
System.out.println("Patient logged in.");
return patient;
}
} else if (doctors.containsKey(username)) {
Doctor doctor = doctors.get(username);
if (doctor.authenticate(password, scanner)) {
System.out.println("Doctor logged in.");
return doctor;
}
} else if (admins.containsKey(username)) {
Admin admin = admins.get(username);
if (admin.authenticate(password, scanner)) {
System.out.println("Admin logged in.");
return admin;
}
}
System.out.println("Authentication failed.");
return null;
}
public void notifyAdmin(String message) {
System.out.println("Admin notification: " + message);
}
public void addPatient(String username, Patient patient) {
patients.put(username, patient);
}
public void addDoctor(String username, Doctor doctor) {
doctors.put(username, doctor);
}


public Patient getPatientByUsername(String username) {
return patients.get(username);
}
public Doctor getDoctorByUsername(String username) {
return doctors.get(username);
}
public Inventory getInventory() {
return inventory;
}
public AppointmentFactory getAppointmentFactory() {
return appointmentFactory;
}
public List<Appointment> getAppointments() {
return appointments;
}
public void addAppointment(Appointment app) {
appointments.add(app);
}
public List<Prescription> getPrescriptions() {
return prescriptions;
}
public void addPrescription(Prescription pres) {
prescriptions.add(pres);
}
}