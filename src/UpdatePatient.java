import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdatePatient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Contact Number: ");
        String contact = sc.nextLine();

        String sql = "UPDATE patient SET contact = ? WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, contact);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Contact Updated Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}