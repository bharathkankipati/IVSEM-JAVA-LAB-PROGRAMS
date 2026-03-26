import java.sql.*;
import java.util.Scanner;

public class LibraryManagementSystem {
    // JDBC URL, username, password
    private static final String URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String USER = "root";   // change if needed
    private static final String PASSWORD = "root"; // change if needed

    private Connection conn;
    private Scanner scanner;

    public LibraryManagementSystem() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            scanner = new Scanner(System.in);
            System.out.println("✅ Connected to Database Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Add Book
    public void addBook() {
        try {
            System.out.print("Enter Title: ");
            String title = scanner.nextLine();
            System.out.print("Enter Author: ");
            String author = scanner.nextLine();
            System.out.print("Enter Price: ");
            double price = scanner.nextDouble();
            System.out.print("Enter Quantity: ");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (price <= 0 || quantity < 0) {
                System.out.println("❌ Invalid input! Price must be > 0 and Quantity ≥ 0.");
                return;
            }

            String sql = "INSERT INTO Books (title, author, price, quantity) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setDouble(3, price);
            ps.setInt(4, quantity);
            ps.executeUpdate();

            System.out.println("✅ Book Added Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Books
    public void viewBooks() {
        try {
            String sql = "SELECT * FROM Books";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n📚 Library Books:");
            System.out.println("---------------------------------------------------");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("book_id") +
                                   ", Title: " + rs.getString("title") +
                                   ", Author: " + rs.getString("author") +
                                   ", Price: " + rs.getDouble("price") +
                                   ", Quantity: " + rs.getInt("quantity"));
            }
            System.out.println("---------------------------------------------------\n");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Book
    public void updateBook() {
        try {
            System.out.print("Enter Book ID to Update: ");
            int bookId = scanner.nextInt();
            System.out.print("Enter New Price: ");
            double price = scanner.nextDouble();
            System.out.print("Enter New Quantity: ");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (price <= 0 || quantity < 0) {
                System.out.println("❌ Invalid input! Price must be > 0 and Quantity ≥ 0.");
                return;
            }

            String sql = "UPDATE Books SET price=?, quantity=? WHERE book_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, price);
            ps.setInt(2, quantity);
            ps.setInt(3, bookId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Book Updated Successfully!");
            } else {
                System.out.println("❌ Book ID not found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Book
    public void deleteBook() {
        try {
            System.out.print("Enter Book ID to Delete: ");
            int bookId = scanner.nextInt();
            scanner.nextLine(); // consume newline

            String sql = "DELETE FROM Books WHERE book_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Book Deleted Successfully!");
            } else {
                System.out.println("❌ Book ID not found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Menu
    public void start() {
        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: updateBook(); break;
                case 4: deleteBook(); break;
                case 5: 
                    System.out.println("👋 Exiting... Goodbye!");
                    return;
                default: System.out.println("❌ Invalid Choice!");
            }
        }
    }

    public static void main(String[] args) {
        LibraryManagementSystem lms = new LibraryManagementSystem();
        lms.start();
    }
}