# Developer Guide

This short developer guide explains where the main components from the SHAMS system design diagram are implemented in the Java codebase. It maps each architectural element (users, appointments, payments, inventory, notifications, concurrency) to the corresponding classes and files.

---

## 1. Core System Controller

### **HealthcareSystem.java**
**Location:** `HealthcareSystem.java`  
Central orchestrator responsible for coordinating the entire system.

Responsibilities:
- Manages in-memory state: users, appointments, inventory, payments.
- Provides core system operations used by CLI menus (book, cancel, pay, prescribe).
- Implements the high-level business logic described in the design diagram.

Represents the **System Controller / Manager** in the architecture.

---

## 2. User Hierarchy (Inheritance Layer)

### **User.java**
Base class for all system users.  
Includes ID, username, password, and simulated MFA authentication.

### **Patient.java**
Extends `User`.  
Patient-specific functions:
- Book / cancel appointments  
- Make payments  
- Telemedicine chat  
- View prescriptions and upcoming appointments  

### **Doctor.java**
Extends `User`.  
Doctor-specific functions:
- Prescribe medications  
- View / approve / cancel appointments  
- Telemedicine  
- Uses `ReentrantLock` to prevent double-booking of appointment slots  

### **Admin.java**
Extends `User`.  
Admin-only features:
- Create patients/doctors dynamically  
- Modify inventory  
- Generate reports  

These four classes implement the **User → Patient / Doctor / Admin** inheritance structure.

---

## 3. Appointment Processing (Factory Pattern)

### **Appointment.java**
Represents an appointment object.  
Handles:
- Slot reservation and cancellation  
- Linking patients to doctors  
- Payment status  
- Triggering observer notifications  

### **AppointmentFactory.java**
Creates new appointments with required validation.  
Implements the **Factory Pattern** used in the module design.

---

## 4. Medical Records & Prescriptions

### **MedicalRecord.java**
Stores doctor notes, diagnosis, and treatment information.

### **Prescription.java**
Represents medication prescribed to a patient.  
Used in conjunction with `Inventory` to verify stock availability.

These classes correspond to the **Medical Record / Prescription** section of the architecture.

---

## 5. Payment Orchestration

### **Payment.java**
Handles:
- Payment creation  
- Payment processing  
- Refunds  
- Linking payments to appointments  

### **PaymentStatus.java**
Enum describing the payment lifecycle:  
`PENDING → PAID → REFUNDED`

Implements the **Payment Module** described in the diagram.

---

## 6. Inventory & Stock Management (Concurrency Layer)

### **Inventory.java**
Thread-safe inventory manager that uses:
- `ReentrantLock` for concurrency control  
- `reserveStock`, `releaseStock`, and `addStock` operations  

This make safe prescription issuance and supports concurrency tests.

Represents the **Inventory / Stock Control** subsystem.

---

## 7. Notification System (Observer Pattern)

### **NotificationObserver.java**
Observer interface used for event-based notifications.

### **Notification.java**
Concrete observer implementation that simulates:
- Appointment confirmations  
- Cancellations  
- Low-stock alerts  
- Payment confirmations  

These two files implement the **Observer Pattern** present in the design.

---

## 8. Application Entry Point & Testing

### **Main.java**
CLI-based entry point for login and interactive menu navigation.

### **TestRunner.java**
Contains:
- Unit tests  
- Integration tests  
- Concurrency simulation tests  
- Appointment locking test cases  


---

## 9. Supporting Enums

### **Status.java**
General status enum used for appointment and medical workflows.

---

This guide help to navigate and evaluate the complex module efficiently.
