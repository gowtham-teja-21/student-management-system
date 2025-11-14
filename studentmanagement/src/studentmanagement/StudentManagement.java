package studentmanagement;

import java.sql.*;
import java.util.Scanner;

public class StudentManagement {
	    public static Connection con = null;
	    public static Scanner in = new Scanner(System.in);
	    public static int Sid;

	    static {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/studentmanagement", "root", "root");
	        } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void main(String[] args) {
	         details();
	    }
    
	   public static void details() {
		   System.out.print("Student login enter 1: \nfaculty Login enter 2 :");
	        String opt = in.next();
	        boolean running = true;
	        while(running) {
	        switch (opt) {
	            case "1":
	                login();
	                break;
	            case "2":
	                faculty();
	                break;
	            default:
	                System.out.println("Invalid option. Please enter 'Student' or 'Faculty'.");
	               running=false;
	               details();
	               
	        }
	        }
	   }
	    
	    // USER LOGIN
	   
	    public static void login() {
	        System.out.println("Enter your user-email:");
	        String usermail = in.next();
	        System.out.println("Enter your password:");
	        String pass = in.next();

	        try {
	        PreparedStatement ps = con.prepareStatement(
	                "SELECT Sid FROM student_details WHERE email=? AND password=?"); {

	            ps.setString(1, usermail);
	            ps.setString(2, pass);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                System.out.println(" Login successful!");
	                Sid = rs.getInt("Sid");
	                userMenu();
	            } else {
	                System.out.println(" Login failed. Please check your credentials.");
	            }
	                }
	             }
	                catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void userMenu() {
	        boolean running = true;
	        while (running) {
	            System.out.println("\nEnter your choice:"
	                    + "\n1. Update"
	                    + "\n2. Find"
	                    + "\n3. Delete"
	                    + "\n4. Logout");

	            int op = in.nextInt();

	            switch (op) {
	                case 1 -> update(4);
	                case 2 -> find();
	                case 3 -> delete();
	                case 4 -> {
	                    System.out.println(" Logged out successfully.");
	                    running = false;
	                     details();
	                }
	                default -> System.out.println("Invalid choice.");
	            }
	        }
	    }

	   
	    // UPDATE FIELDS
	 
	    public static void update(int a) {
	        System.out.println("Which field do you want to update? (email/contact/name/address/password)");
	        String field = in.next().toLowerCase();

	        switch (field) {
	            case "email" -> upEmail();
	            case "contact" -> upContact();
	            case "name" -> upName();
	            case "address", "add" -> upAddress();
	            case "password" -> upPass();
	            default -> System.out.println("Invalid field name.");
	        }
	    }

	    public static void upName() {
	        System.out.println("Enter the new name:");
	        String name = in.next();
	        try {
	        PreparedStatement ps = con.prepareStatement(
	                "UPDATE student_details SET name=? WHERE Sid=?"); 
	            ps.setString(1, name);
	            ps.setInt(2, Sid);
	            ps.executeUpdate();
	            System.out.println(" Name updated successfully!");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void upContact() {
	        System.out.println("Enter the new contact:");
	        long contact = in.nextLong();
	        try (PreparedStatement ps = con.prepareStatement(
	                "UPDATE student_details SET contact=? WHERE Sid=?")) {
	            ps.setLong(1, contact);
	            ps.setInt(2, Sid);
	            ps.executeUpdate();
	            System.out.println(" Contact updated successfully!");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void upEmail() {
	        System.out.println("Enter the new email:");
	        String email = in.next();
	        try (PreparedStatement ps = con.prepareStatement(
	                "UPDATE student_details SET email=? WHERE Sid=?")) {
	            ps.setString(1, email);
	            ps.setInt(2, Sid);
	            ps.executeUpdate();
	            System.out.println(" Email updated successfully!");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void upAddress() {
	        System.out.println("Enter the new address:");
	        String add = in.next();
	        try (PreparedStatement ps = con.prepareStatement(
	                "UPDATE student_details SET address=? WHERE Sid=?")) {
	            ps.setString(1, add);
	            ps.setInt(2, Sid);
	            ps.executeUpdate();
	            System.out.println(" Address updated successfully!");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void upPass() {
	        System.out.println("Enter the new password:");
	        String pass = in.next();
	        try (PreparedStatement ps = con.prepareStatement(
	                "UPDATE student_details SET password=? WHERE Sid=?")) {
	            ps.setString(1, pass);
	            ps.setInt(2, Sid);
	            ps.executeUpdate();
	            System.out.println(" Password updated successfully!");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	  
	    // FIND / DELETE
	  
	    public static void find() {
	        try (PreparedStatement ps = con.prepareStatement(
	                "SELECT * FROM student_details WHERE Sid=?")) {
	            ps.setInt(1, Sid);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                System.out.println("\n Student Details:");
	                System.out.println("ID: " + rs.getInt("Sid"));
	                System.out.println("Name: " + rs.getString("name"));
	                System.out.println("Address: " + rs.getString("address"));
	                System.out.println("Contact: " + rs.getLong("contact"));
	                System.out.println("Email: " + rs.getString("email"));
	                System.out.println("Password: " + rs.getString("password"));
	            } else {
	                System.out.println(" Student not found!");
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void delete() {
	        try (PreparedStatement ps = con.prepareStatement(
	                "DELETE FROM student_details WHERE Sid=?")) {
	            ps.setInt(1, Sid);
	            int rows = ps.executeUpdate();
	            System.out.println(" " + rows + " record(s) deleted successfully!");
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    	    // ADMIN LOGIN
	    
	    public static void faculty() {
	        System.out.println("Enter your Faculty email:");
	        String email = in.next();
	        System.out.println("Enter your Faculty password:");
	        String pass = in.next();

	        try (PreparedStatement ps = con.prepareStatement(
	                "SELECT Sid FROM student_details WHERE email=? AND password=?")) {

	            ps.setString(1, email);
	            ps.setString(2, pass);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                Sid = rs.getInt("Sid");
	                System.out.println(" Faculty logged in successfully!");
	                facultyMenu();
	            } else {
	                System.out.println(" Invalid Faculty credentials.");
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void facultyMenu() {
	        boolean running = true;
	        while (running) {
	            System.out.println("\nEnter your choice:"
	                    + "\n1. Insert"
	                    + "\n2. Update"
	                    + "\n3. Find"
	                    + "\n4. Delete"
	                    + "\n5. Find All"
	                    + "\n6. Exit");

	            int op = in.nextInt();

	            switch (op) {
	                case 1 -> insert();
	                case 2 -> update("from Faculty");
	                case 3 -> find();
	                case 4 -> delete();
	                case 5 -> findAll();
	                case 6 -> {
	                    System.out.println(" Exiting Faculty...");
	                    running = false;
	                    details();
	                }
	                default -> System.out.println("Invalid choice!");
	            }
	        }
	    }

	   
	    // admin opetions
	  
	    public static void insert() {
	        try {
	        	PreparedStatement ps = con.prepareStatement("INSERT INTO student_details VALUES (?, ?, ?, ?, ?, ?)"); 

	            System.out.println("Enter number of records to insert:");
	            int noRe = in.nextInt();

	            for (int i = 1; i <= noRe; i++) {
	                System.out.println("Enter \n Sid \n name\n  address\n  contact\n  email\n  password \n");
	                int id = in.nextInt();
	                String name = in.next();
	                String add = in.next();
	                long cnt = in.nextLong();
	                String mail = in.next();
	                String pas = in.next();

	                ps.setInt(1, id);
	                ps.setString(2, name);
	                ps.setString(3, add);
	                ps.setLong(4, cnt);
	                ps.setString(5, mail);
	                ps.setString(6, pas);
	                
	                ps.executeUpdate();
	                System.out.println(" Record " + i + " inserted successfully!");
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void findAll() {
	        System.out.println("\n All Students Records:");
	        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM student_details");
	             ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {
	                System.out.println("ID: " + rs.getInt("Sid"));
	                System.out.println("Name: " + rs.getString("name"));
	                System.out.println("Address: " + rs.getString("address"));
	                System.out.println("Contact: " + rs.getLong("contact"));
	                System.out.println("Email: " + rs.getString("email"));
	                System.out.println("Password: " + rs.getString("password"));
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    public static void update(String s) {
	        System.out.println("Which field do you want to update? (email/contact/name/address/password)");
	        String field = in.next().toLowerCase();

	        switch (field) {
	            case "email" -> upEmail();
	            case "contact" -> upContact();
	            case "name" -> upName();
	            case "address", "add" -> upAddress();
	            case "password" -> upPass();
	            default -> System.out.println("Invalid field name.");
	        }
	}
}
