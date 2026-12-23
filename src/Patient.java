import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Patient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sql = "INSERT INTO patient " +
                "(patient_name, age, gender, contact, address) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 1; i <= 5; i++) {

                System.out.println("\nEnter Patient " + i + " Details");

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Gender: ");
                String gender = sc.nextLine();

                System.out.print("Enter Contact: ");
                String contact = sc.nextLine();

                System.out.print("Enter Address: ");
                String address = sc.nextLine();

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, gender);
                ps.setString(4, contact);
                ps.setString(5, address);

                ps.executeUpdate();

                System.out.println("Patient Registered Successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}