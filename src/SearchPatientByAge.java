import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SearchPatientByAge {

    public static void main(String[] args) {

        String sql = "SELECT * FROM patient WHERE age > ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 50);

            ResultSet rs = ps.executeQuery();

            System.out.println("Patients Above 50 Years:");

            while (rs.next()) {

                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("patient_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Contact: " + rs.getString("contact"));
                System.out.println("----------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}