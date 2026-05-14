package javajdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class EmpInsert {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/emp";
        String user = "root";
        String password = "root";

        try {

            
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            sc.nextLine(); 

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Employee Age: ");
            int age = sc.nextInt();

            
            String query = "INSERT INTO empdetails (id, name, age) VALUES (?, ?, ?)";

            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(url, user, password);

            
            PreparedStatement ps = con.prepareStatement(query);

            
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);

            
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee record inserted successfully!");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}