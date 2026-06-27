import java.sql.*;
import java.util.Scanner;

public class LoginSystem {

    static final String url = "jdbc:mysql://localhost:3306/userdb";
    static final String user = "root";
    static final String pass = "your_password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> register(sc);
                case 2 -> login(sc);
                case 3 -> System.exit(0);
            }
        }
    }

    static void register(Scanner sc) {
        try {
            System.out.print("Enter username: ");
            String username = sc.next();
            System.out.print("Enter password: ");
            String password = sc.next();

            Connection con = DriverManager.getConnection(url, user, pass);
            String query = "INSERT INTO users(username, password) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);

            ps.executeUpdate();
            System.out.println("Registration Successful!");

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void login(Scanner sc) {
        try {
            System.out.print("Enter username: ");
            String username = sc.next();
            System.out.print("Enter password: ");
            String password = sc.next();

            Connection con = DriverManager.getConnection(url, user, pass);
            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful!");
            } else {
                System.out.println("Invalid Credentials!");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}