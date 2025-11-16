import java.util.Date;

public class Appointment {
    private String id;
    private Date date;
    private Status status;
    private Prescription prescription;
    private Payment payment;
    private NotificationObserver observer;

    public Appointment(String id, Date date) {
        this.id = id;
        this.date = date;
        this.status = Status.PENDING;
        this.observer = new NotificationObserver();
    }

    public void reserveSlot() {
        if (status == Status.PENDING) {
            status = Status.RESERVED;
            System.out.println("Slot reserved for appointment ID: " + id);
            observer.update(this);
        } else {
            System.out.println("Slot reservation failed for appointment ID: " + id);
        }
    }

    public void cancel() {
        if (status == Status.RESERVED) {
            status = Status.CANCELLED;
            if (payment != null) {
                payment.refund();
            }
            System.out.println("Appointment cancelled: " + id);
            observer.update(this);
        }
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public Date getDate() {
        return date;
    }

    public Status getStatus() {
        return status;
    }

    public void setPrescription(Prescription prescription) {
        this.prescription = prescription;
    }

    public Prescription getPrescription() {
        return prescription;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Payment getPayment() {
        return payment;
    }
}