import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DisplayAppointments {

    public static void main(String[] args) {

        String sql = "SELECT p.patient_name, d.doctor_name, " +
                "a.appointment_date, a.reason, a.status " +
                "FROM appointment a " +
                "JOIN patient p ON a.patient_id = p.patient_id " +
                "JOIN doctor d ON a.doctor_id = d.doctor_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("===== APPOINTMENT DETAILS =====");

            while (rs.next()) {

                System.out.println("Patient Name: " +
                        rs.getString("patient_name"));

                System.out.println("Doctor Name: " +
                        rs.getString("doctor_name"));

                System.out.println("Appointment Date: " +
                        rs.getString("appointment_date"));

                System.out.println("Reason: " +
                        rs.getString("reason"));

                System.out.println("Status: " +
                        rs.getString("status"));

                System.out.println("--------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}