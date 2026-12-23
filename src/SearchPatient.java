import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchPatient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID to Search: ");
        int id = sc.nextInt();

        String sql = "SELECT * FROM patient WHERE patient_id = ?";


        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nPatient Found!");
                System.out.println("ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("patient_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Contact: " + rs.getString("contact"));
                System.out.println("Address: " + rs.getString("address"));
            } else {
                System.out.println("Patient Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}