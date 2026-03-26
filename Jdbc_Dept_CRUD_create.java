
import java.sql.*;
import java.util.Scanner;

public class create {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb", "root", "Lucky@123");

            Scanner sc = new Scanner(System.in);
            Statement s = con.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS Department (" +
                         "did INT PRIMARY KEY, " +
                         "dname VARCHAR(50), " +
                         "dlocation VARCHAR(50))";

            s.executeUpdate(sql);
            System.out.println("Table created");
            s.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }     
}