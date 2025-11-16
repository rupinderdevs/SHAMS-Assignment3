# README.md for SHAMS Assignment 3 Code Repository

## Overview
This repository contains the Java implementation for the Smart Healthcare Appointment & Management System (SHAMS) - Assignment 3's complex module: Appointment Processing with Payment Orchestration. It demonstrates OOP principles, design patterns (Factory, Observer), concurrency (ReentrantLock), interactive CLI menus, dynamic user creation (patients/doctors via admin), simulated MFA/telemedicine, and in-memory state management. GUI is optional—focus is on command-line/API-style functionality.

Key Features:
- Role-based logins with MFA simulation.
- Appointment booking/cancellation with slot concurrency.
- Payment processing/refunds.
- Prescription/inventory checks with low-stock notifications.
- Telemedicine chat simulation.
- Admin-only dynamic creation of patients/doctors (admins hardcoded).
- Custom TestRunner for unit/integration/concurrency tests.

## Requirements
- **OS:** Any (tested on Windows 11, macOS Ventura, Linux Ubuntu).
- **Java Version:** JDK 17 or higher (uses features like records/enums if extended).
- **Tools:** VS Code or IntelliJ for editing/running; no external libraries (standard Java only).
- **Dependencies:** None—pure Java.

## Build and Run Instructions
1. Clone/download the repository and navigate to the code directory.
2. Place all `.java` files (e.g., Main.java, User.java, Patient.java, etc.) in one folder.
3. Compile: `javac *.java` (or use IDE build).
4. Run Main App: `java Main` (starts CLI login loop).
5. Run Tests: `java -ea TestRunner` (enables assertions for automated tests; logs passes/fails).

If compilation errors occur (e.g., missing classes), ensure all files are present—repo includes: User.java, Patient.java, Doctor.java, Admin.java, Appointment.java, MedicalRecord.java, Prescription.java, Payment.java, Notification.java, Inventory.java, AppointmentFactory.java, NotificationObserver.java, Status.java, PaymentStatus.java, HealthcareSystem.java, Main.java, TestRunner.java.

## Sample Data and Steps
- **Initial Hardcoded Users:**
  - Patient: Username="patient1", Password="pass" (ID: P001).
  - Doctor: Username="doctor1", Password="pass" (ID: D001, Specialty: General).
  - Admin: Username="admin1", Password="pass" (ID: A001) – Hardcoded; cannot create more admins.
- **Inventory Samples:** Aspirin=100, Antibiotic=50 (in-memory).
- **Slots Samples:** Doctor slots: 2025-11-04 10:00, 2025-11-04 11:00 (format: yyyy-MM-dd HH:mm).

**Demo Flow (Run `java Main`):**
1. Login: Enter username (e.g., "admin1"), password ("pass"). MFA code prints—re-enter it.
2. Admin Menu: Choose 3 to create user (e.g., Role=patient, Username=newpatient, Password=newpass, ID=P002). Logout (option 4).
3. Relogin as "newpatient"/"newpass" (MFA again).
4. Patient Menu: Book Appointment (option 1): Enter doctor="doctor1", view slots, pick one (e.g., "2025-11-04 10:00")—reserves with notification.
5. Make Payment (option 6): Enter appointment ID (e.g., A001), amount=50.0—processes.
6. Telemedicine (option 5): Chat simulation—type messages, 'exit' to end.
7. Cancel Appointment (option 3): Enter ID—cancels, refunds, notifies.
8. Switch to doctor1 login: Prescribe (option 3): Enter patient="newpatient", med="Aspirin", qty=10—checks inventory; if low (<10 left), admin notified.
9. For Concurrency: In TestRunner, threads compete—logs show safe reserves (no overbooking).

**Test Demo (Run `java -ea TestRunner`):**
- Outputs logs for TC01-TC10 (e.g., "Reserved 50... Insufficient..." for concurrency).
- All pass; simulates failures if asserts trigger.

## Developer Guide
- **Core Files:**
  - `HealthcareSystem.java`: Manages in-memory state (users, appointments, inventory); addPatient/addDoctor for dynamics.
  - `User.java`: Base with authenticate (MFA sim via random code/input).
  - `Patient.java`: Menu for book/change/cancel/view/telemedicine/payment.
  - `Doctor.java`: Menu for view/update/prescribe/telemedicine; ReentrantLock for slots.
  - `Admin.java`: Menu for reports/inventory/createUser (patient/doctor only—no admin creation).
  - `Appointment.java`: reserveSlot/cancel with observer notify.
  - `Payment.java`: process/refund simulation.
  - `Inventory.java`: Thread-safe reserve/release/addStock with ReentrantLock.
  - `NotificationObserver.java` / `Notification.java`: Observer pattern for updates.
  - `AppointmentFactory.java`: Factory for creating appointments.
  - `Main.java`: CLI entry with login loop.
  - `TestRunner.java`: Custom assertions for automated tests (unit/integration/concurrency).
- **Patterns/Principles:** Inheritance (users), Polymorphism (authenticate), Encapsulation (private fields), Factory (appointments), Observer (notifications).
- **Concurrency:** Locks in Inventory/Doctor prevent races—test via TestRunner.
- **Extensions:** In-memory only; add DB (e.g., JDBC) for persistence if needed.
- **Git History:** Commits show individual contributions (e.g., Anil: concurrency fixes).

