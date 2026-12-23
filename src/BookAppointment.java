import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class BookAppointment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        int patientId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Doctor ID: ");
        int doctorId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Appointment Date (YYYY-MM-DD HH:MM:SS): ");
        String date = sc.nextLine();

        System.out.print("Enter Reason: ");
        String reason = sc.nextLine();

        String sql = "INSERT INTO appointment " +
                "(patient_id, doctor_id, appointment_date, reason, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setString(3, date);
            ps.setString(4, reason);
            ps.setString(5, "Booked");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Appointment Booked Successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}