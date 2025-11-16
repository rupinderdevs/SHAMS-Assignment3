public class NotificationObserver {
    public void update(Appointment appointment) {
        String message = "Appointment " + appointment.getId() + " status updated to " + appointment.getStatus();
        Notification notification = new Notification(message);
        notification.send();
    }
}