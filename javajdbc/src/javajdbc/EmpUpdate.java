package javajdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class EmpUpdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/emp";
        String user = "root";
        String password = "root";

        try {

            
            System.out.print("Enter Employee ID to update: ");
            int id = sc.nextInt();

            sc.nextLine(); 

            System.out.print("Enter new name: ");
            String name = sc.nextLine();

            System.out.print("Enter new age: ");
            int age = sc.nextInt();

            
            String query = "UPDATE empdetails SET name = ?, age = ? WHERE id = ?";

            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(url, user, password);

            
            PreparedStatement ps = con.prepareStatement(query);

           
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);

            
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee record updated successfully!");
            } else {
                System.out.println("Employee ID not found.");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
