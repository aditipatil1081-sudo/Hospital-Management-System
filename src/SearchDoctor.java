import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchDoctor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        String sql = "SELECT * FROM doctor WHERE specialization = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, specialization);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nDoctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Name: " + rs.getString("doctor_name"));
                System.out.println("Specialization: " + rs.getString("specialization"));
                System.out.println("Contact: " + rs.getString("contact"));
                System.out.println("Experience: " + rs.getInt("experience"));
                System.out.println("------------------------");
            }

            if (!found) {
                System.out.println("No Doctor Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}