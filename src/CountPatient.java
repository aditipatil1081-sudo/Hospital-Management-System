import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CountPatient {

    public static void main(String[] args) {

        String sql = "SELECT COUNT(*) AS total FROM patient";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Total Registered Patients: "
                        + rs.getInt("total"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}