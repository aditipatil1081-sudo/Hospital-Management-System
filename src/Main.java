import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_demo?useSSL=false";
        String user = "root";
        String password = "Aditi@19";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO student (id, name, email) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 1);
            ps.setString(2, "Rahul");
            ps.setString(3, "rahul@gmail.com");

            ps.executeUpdate();

            System.out.println("Student Record Inserted Successfully!");

            ps.close();
            con.close();

            System.out.println("Connection Closed Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}