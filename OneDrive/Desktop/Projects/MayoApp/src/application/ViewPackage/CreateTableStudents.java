package application.ViewPackage;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTableStudents {
	
	private String url;
	private String user;
	private String password;
	
	public CreateTableStudents() {
	     url = "jdbc:postgresql://localhost:5432/school";
         user = "postgres"; 
        password = "Mouna1817";
	}
	
	public void CreateStudents() {

        String createTableSQL = "CREATE TABLE  IF NOT EXISTS students ("
                + "id SERIAL PRIMARY KEY, "
                + "firstname VARCHAR(50) NOT NULL, "
                + "secondname VARCHAR(50) NOT NULL, "
                + "phonenumber VARCHAR(10) NOT NULL, "
                + "startdate DATE NOT NULL, "
                +"\"group\" VARCHAR(50) NOT NULL,"
                + "payed VARCHAR(10) NOT NULL,"
                + "lastUpdate INTEGER)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(createTableSQL);
            System.out.println("Table 'students' created successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	
	public void CreateArchive() {

	    String createTableSQL = "CREATE TABLE IF NOT EXISTS archive ("
	            + "id SERIAL PRIMARY KEY, "
	            + "firstname VARCHAR(50) NOT NULL, "
	            + "secondname VARCHAR(50) NOT NULL, "
	            + "phonenumber VARCHAR(15) NOT NULL, "
	            + "startdate DATE NOT NULL, "
	            + "\"group\" VARCHAR(50) NOT NULL, "
	            + "payed VARCHAR(10) NOT NULL, "
	            + "lastUpdate INTEGER)";

	    try (Connection conn = DriverManager.getConnection(url, user, password);
	         Statement stmt = conn.createStatement()) {

	        stmt.executeUpdate(createTableSQL);
	        System.out.println("Table 'archive' created successfully!");

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	public void InsertStudents() {
	    String insertSQL = "INSERT INTO students (firstname, secondname, phonenumber, startdate, \"group\", payed,lastUpdate) VALUES (?, ?, ?, ?, ?, ?,?)";

	    try (Connection conn = DriverManager.getConnection(url, user, password);
	         PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

	      

	        // Execute batch insert
	        pstmt.executeBatch();
	        System.out.println("students inserted successfully!");
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	
	public void SelectStudent() {


        String query = "SELECT * FROM students";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        ", Name: " + rs.getString("firstname") + " " + rs.getString("secondname") +
                        ", Phone: " + rs.getString("phonenumber") +
                        ", Date d'entree: " + rs.getDate("date_d_entree") +
                        ", group:"+rs.getInt("group")+
                        ", Payed: " + rs.getString("payed"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
	}

	
	}


