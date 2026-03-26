import java.sql.*;
import java.util.Scanner;

public class Jdbc_Dept_CRUD_insert {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb", "root", "Lucky@123");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter dept id: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter dept name: ");
            String name = sc.nextLine();

            System.out.print("Enter dept location: ");
            String location = sc.nextLine();
            PreparedStatement ps1 =
                    con.prepareStatement("INSERT INTO Department VALUES(?,?,?)");
            ps1.setInt(1, id);
            ps1.setString(2, name);
            ps1.setString(3, location);

            ps1.executeUpdate();
            System.out.println("Inserted successfully!");
            ps1.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}