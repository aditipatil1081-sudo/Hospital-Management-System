import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DoctorAppointmentCount {

    public static void main(String[] args) {

        String sql = "SELECT d.doctor_name, COUNT(a.appointment_id) AS total " +
                "FROM doctor d " +
                "LEFT JOIN appointment a ON d.doctor_id = a.doctor_id " +
                "GROUP BY d.doctor_id, d.doctor_name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("===== DOCTOR APPOINTMENT REPORT =====");

            while (rs.next()) {

                System.out.println("Doctor Name: " +
                        rs.getString("doctor_name"));

                System.out.println("Total Appointments: " +
                        rs.getInt("total"));

                System.out.println("--------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}