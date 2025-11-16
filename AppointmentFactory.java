import java.util.Date;

public class AppointmentFactory {
    public Appointment createAppointment(String type, String id, Date date) {
        if ("standard".equals(type)) {
            return new Appointment(id, date);
        }
        throw new IllegalArgumentException("Unknown appointment type");
    }
}