import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertDoctor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sql = "INSERT INTO doctor " +
                "(doctor_name, specialization, contact, experience) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 1; i <= 3; i++) {

                System.out.println("\nEnter Doctor " + i + " Details");

                System.out.print("Doctor Name: ");
                String name = sc.nextLine();

                System.out.print("Specialization: ");
                String specialization = sc.nextLine();

                System.out.print("Contact: ");
                String contact = sc.nextLine();

                System.out.print("Experience: ");
                int experience = Integer.parseInt(sc.nextLine());

                ps.setString(1, name);
                ps.setString(2, specialization);
                ps.setString(3, contact);
                ps.setInt(4, experience);

                ps.executeUpdate();

                System.out.println("Doctor Registered Successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}