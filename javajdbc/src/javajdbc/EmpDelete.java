package javajdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class EmpDelete {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/emp";
        String user = "root";
        String password = "root";

        try {

            
            System.out.print("Enter Employee ID to delete: ");
            int id = sc.nextInt();

           
            String query = "DELETE FROM empdetails WHERE id = ?";

           
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(url, user, password);

            
            PreparedStatement ps = con.prepareStatement(query);

            
            ps.setInt(1, id);

            
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee record deleted successfully!");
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