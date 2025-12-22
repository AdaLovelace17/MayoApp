package application.ViewPackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PostgreSQLConnection {
	
	public void connectTodataBase() {
			String url = "jdbc:postgresql://localhost:5432/postgres"; // Change 'your_database'
	        String user = "postgres"; // Change this
	        String password = "Mouna1817"; // Change this

	        try {
	            // Load PostgreSQL JDBC Driver
	            Class.forName("org.postgresql.Driver");

	            // Establish connection
	            Connection conn = DriverManager.getConnection(url, user, password);
	            System.out.println("Connected to PostgreSQL successfully!");

	            // Close connection
	            conn.close();
	        } catch (ClassNotFoundException e) {
	            System.out.println("PostgreSQL JDBC Driver not found.");
	            e.printStackTrace();
	        } catch (SQLException e) {
	            System.out.println("Connection failed.");
	            e.printStackTrace();
	        }
	    }
	
	 public void dropDatabase() {
	        String url = "jdbc:postgresql://localhost:5432/"; // Change 'your_database'
	        String user = "postgres"; // Change this
	        String password = "Mouna1817"; // Change this

	        try (Connection conn = DriverManager.getConnection(url, user, password);
	             Statement stmt = conn.createStatement()) {

	            String sql = "DROP DATABASE IF EXISTS School"; // Replace 'School' with your target database name
	            stmt.executeUpdate(sql);
	            System.out.println("Database dropped successfully!");

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	
	 public void CreateDateBase() {
		    String url = "jdbc:postgresql://localhost:5432/postgres"; // Connect to default 'postgres' DB
		    String user = "postgres"; 
		    String password = "Mouna1817"; 

		    String dbName = "School";

		    try (Connection conn = DriverManager.getConnection(url, user, password);
		         Statement stmt = conn.createStatement()) {

		        // Check if database exists
		        String checkDbExists = "SELECT 1 FROM pg_database WHERE datname = '" + dbName + "'";
		        ResultSet rs = stmt.executeQuery(checkDbExists);

		        if (!rs.next()) {
		            // Database does NOT exist, so create it
		            String createDb = "CREATE DATABASE " + dbName;
		            stmt.executeUpdate(createDb);
		            System.out.println("Database '" + dbName + "' created successfully!");
		        } else {
		            System.out.println("Database '" + dbName + "' already exists.");
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}

}
