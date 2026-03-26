import java.sql.*;
import java.util.Scanner;

public class Jdbc_Dept_CRUD_read {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb", "root", "Lucky@123");

            Scanner sc = new Scanner(System.in);
            Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM Department"); 
                        while (rs.next()) {
                            System.out.println(
                            rs.getInt(1) + " " + rs.getString(2)+" " + rs.getString(3));
                        }
            break;
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        
    }
}