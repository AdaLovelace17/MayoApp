package application.ViewPackage;

import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.ResourceBundle;

import dataPackage.student;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

public class OperationViewPageController extends HomeViewPageController implements Initializable {
	@FXML
    private TableView<student> table;
    @FXML
    private TableColumn<student, String> firstname;
    @FXML
    private TableColumn<student, String> secondname;
    @FXML
    private TableColumn<student, String> id;
    @FXML
    private TableColumn<student, String> phonenumber;
    @FXML
    private TableColumn<student, Date> startdate;
    @FXML
    private TableColumn<student, String> group;
    @FXML
    private TableColumn<student, String> payed;
    @FXML
    private TextField searchField;
    @FXML
    private ComboBox<String> grp;
    @FXML
    private ComboBox<String> py;
    @FXML
    private ComboBox<String> grp1,grp2;
    @FXML
    private ComboBox<String> py1;
    @FXML
    private TextField Id,fn, ln,fnum,Id1,fn1, ln1,fnum1;
    @FXML
    private Button searchButton;
    @FXML
    private DatePicker sd;
    @FXML
    private DatePicker sd1;
    @FXML 
    private Text message;

   
    private ObservableList<student> studentList = FXCollections.observableArrayList();
    private FilteredList<student> filteredList;
    private ObservableList<student> allStudents = FXCollections.observableArrayList();
    private ObservableList<student> filteredStudents = FXCollections.observableArrayList();

    private ArrayList IdList=new ArrayList();
    
    private String url;
 	private String user;
 	private String password;

 	int i = 0;
    public void CreateConnection() {
	      url = "jdbc:postgresql://localhost:5432/school";
       user = "postgres"; 
      password = "Mouna1817";
	}
    @FXML
    private void addStudent() {
        CreateConnection();
        
        String firstName = fn.getText();
        String lastName = ln.getText();
        String phoneNumber = fnum.getText();
        
        // Get the selected value from ComboBox for "group" and "payed"
        String ggrp = grp.getValue();  // Assuming grp is a ComboBox<String>
        String paying = py.getValue(); // Assuming py is a ComboBox<String>

        LocalDate startDate = sd.getValue();
        if(firstName != null && lastName != null && phoneNumber != null && ggrp != null && paying != null && startDate != null) {
         
        	
        
        String insertSQL = "INSERT INTO students (id, firstname, secondname, phonenumber, startdate, \"group\", payed,lastUpdate) VALUES (?, ?, ?, ?, ?, ?, ?,?)";
        
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            // Get the maximum ID from the database
            String maxIdSQL = "SELECT MAX(id) FROM students";
            PreparedStatement pstmtMax = conn.prepareStatement(maxIdSQL);
            ResultSet rs = pstmtMax.executeQuery();
            int nextId = 1; // Default to 1 if no rows exist
            if (rs.next()) {
                nextId = rs.getInt(1) + 1; // Increment by 1
            }

            // Now insert the new student with the incremented ID
            try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
                pstmt.setInt(1, nextId);  // Set the incremented ID
                pstmt.setString(2, firstName);
                pstmt.setString(3, lastName);
                pstmt.setString(4, phoneNumber);
                pstmt.setDate(5, Date.valueOf(startDate));
                pstmt.setString(6, ggrp);
                pstmt.setString(7, paying);
                pstmt.setInt(8, 0);

                pstmt.executeUpdate();
                message.setText("Student added successfully!");
                message.setVisible(true);
                i++;
                loadStudentsFromDatabase();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            message.setText("Error adding student.");
            message.setVisible(true);
        }
 	  
        }else {
        	message.setText("There are empty fields!!");
        	message.setVisible(true);
        }
        table.getSortOrder().add(id); // Sorts based on the ID column
        table.sort(); // Apply sorting
        table.refresh();

    }

    private boolean hasChanges(student selectedStudent, String firstName, String lastName, String phoneNumber, LocalDate startDate, String group, String paying) {
        // Get the existing values from the selected student
        String existingFirstName = selectedStudent.getFirstname().toString().trim();
        String existingLastName = selectedStudent.getSecondname().toString().trim();
        String existingPhoneNumber = selectedStudent.getPhonenumber().toString().trim();
        LocalDate existingStartDate = selectedStudent.getDateDEntree() != null ? selectedStudent.getDateDEntree().get().toLocalDate() : null;
        String existingGroup = selectedStudent.getGroup().trim();
        String existingPaying = selectedStudent.isPayed();

        // Compare input fields with existing student data
        boolean isFirstNameChanged = !firstName.trim().equals(existingFirstName);
        boolean isLastNameChanged = !lastName.trim().equals(existingLastName);
        boolean isPhoneNumberChanged = !phoneNumber.trim().equals(existingPhoneNumber);
        boolean isStartDateChanged = (startDate != null && !startDate.equals(existingStartDate)) || (startDate == null && existingStartDate != null);
        boolean isGroupChanged = !group.trim().equals(existingGroup);
        boolean isPayingChanged = !paying.equals(existingPaying);

        // Debugging output
        System.out.println("First name change: " + isFirstNameChanged);
        System.out.println("Last name change: " + isLastNameChanged);
        System.out.println("Phone number change: " + isPhoneNumberChanged);
        System.out.println("Start date change: " + isStartDateChanged);
        System.out.println("Group change: " + isGroupChanged);
        System.out.println("Paying change: " + isPayingChanged);

        // Return true if any field has changed
        return isFirstNameChanged || isLastNameChanged || isPhoneNumberChanged || isStartDateChanged || isGroupChanged || isPayingChanged;
    }

    @FXML
    private void updateStudent() {
        CreateConnection();
        student selectedStudent = table.getSelectionModel().getSelectedItem();
        
        if (selectedStudent == null) {
            message.setText("No student selected.");
            message.setVisible(true);
            return;
        }
        if (fn1.getText().isEmpty() &&
        	    ln1.getText().isEmpty() &&
        	    fnum1.getText().isEmpty() &&
        	    (sd1.getValue() == null || sd1.getValue().toString().isEmpty()) &&
        	    Id.getText().isEmpty() &&
        	    (grp1.getValue() == null || grp1.getValue().toString().isEmpty()) &&
        	    (py1.getValue() == null || py1.getValue().toString().isEmpty())) {

        fn1.setText(selectedStudent.getFirstname().toString());
        ln1.setText(selectedStudent.getSecondname().toString());
        fnum1.setText(selectedStudent.getPhonenumber().toString());
        
        if (selectedStudent.getDateDEntree() != null && selectedStudent.getDateDEntree().get() != null) {
            Date date = selectedStudent.getDateDEntree().get();
            LocalDate localDate = date.toLocalDate();
            sd1.setValue(localDate);
        } else {
            sd1.setValue(null);
        }

        Id.setText("" + selectedStudent.getId());
        grp1.setValue(selectedStudent.getGroup());
        py1.setValue(selectedStudent.isPayed() + "");}

        // Get user inputs
        String firstName = fn1.getText();
        String lastName = ln1.getText();
        String phoneNumber = fnum1.getText();
        LocalDate startDate = sd1.getValue();
        String iD = Id.getText();
        String group = grp1.getValue().toString();
        String paying = py1.getValue().toString();

        if (iD == null || iD.trim().isEmpty()) {
            message.setText("No ID entered.");
            message.setVisible(true);
            return;
        }

        // Check if any changes have occurred
        if (selectedStudent != null && hasChanges(selectedStudent, firstName, lastName, phoneNumber, startDate, group, paying)) {
            String query = "UPDATE students SET firstname=?, secondname=?, phonenumber=?, startdate=?, \"group\"=?, payed=?, lastUpdate=? WHERE id=?";

            try (Connection conn = DriverManager.getConnection(url, user, password);
                 PreparedStatement pstmt = conn.prepareStatement(query)) {
            	 int currentDay = LocalDate.now().getDayOfMonth();
            	 int lastUpdateValue = hasPayedChanged(selectedStudent, paying) ? 1 : 0;

            	 pstmt.setString(1, firstName);
            	 pstmt.setString(2, lastName);
            	 pstmt.setString(3, phoneNumber);
            	 pstmt.setDate(4, (startDate != null) ? Date.valueOf(startDate) : null);
            	 pstmt.setString(5, group);
            	 pstmt.setString(6, paying);
            	 pstmt.setInt(7, lastUpdateValue);  // <-- set dynamically
            	 pstmt.setInt(8, Integer.parseInt(iD));
                int rowsUpdated = pstmt.executeUpdate();

                if (rowsUpdated > 0) {
                    System.out.println("Student updated successfully.");
                    message.setText("Student updated successfully.");
                    message.setVisible(true);
                    loadStudentsFromDatabase(); // Refresh table
                } else {
                    message.setText("No student found with ID " + iD);
                    message.setVisible(true);
                }

            } catch (SQLException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                message.setText("Invalid ID format. Please enter a valid number.");
                message.setVisible(true);
            }
        } else {
            message.setText("No changes detected.");
            message.setVisible(true);
        }
        table.getSortOrder().add(id); // Sorts based on the ID column
        table.sort(); // Apply sorting
        table.refresh();
 
    }

    private boolean hasPayedChanged(student selectedStudent, String newPayed) {
        String currentPayed = selectedStudent.isPayed() + ""; // assuming isPayed() returns a boolean or string
        return !currentPayed.equals(newPayed);
    }

    @FXML
    private void ArchiveStudent() {
        String iD = Id1.getText().trim();

        if (iD.isEmpty()) {
            message.setText("No ID entered.");
            message.setVisible(true);
            return;
        }

        CreateConnection();
        student selectedStudent = table.getSelectionModel().getSelectedItem();

        if (selectedStudent != null) {
            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                int studentId = Integer.parseInt(iD);

                // ✅ Find the next id for archive
                int nextArchiveId = 1;
                String getMaxId = "SELECT COALESCE(MAX(id), 0) + 1 AS next_id FROM archive";
                try (PreparedStatement stmt = conn.prepareStatement(getMaxId);
                     ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        nextArchiveId = rs.getInt("next_id");
                    }
                }

                // ✅ Insert with manual id into archive
                String insertSQL = """
                    INSERT INTO archive (id, firstname, secondname, phonenumber, startdate, "group", payed, lastUpdate)
                    SELECT ?, firstname, secondname, phonenumber, startdate, "group", payed, lastUpdate
                    FROM students WHERE id = ?;
                """;

                try (PreparedStatement insertStmt = conn.prepareStatement(insertSQL)) {
                    insertStmt.setInt(1, nextArchiveId);
                    insertStmt.setInt(2, studentId);
                    insertStmt.executeUpdate();
                }

                // ✅ Delete from students
                String deleteQuery = "DELETE FROM students WHERE id = ?";
                try (PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery)) {
                    deleteStmt.setInt(1, studentId);
                    int rowsDeleted = deleteStmt.executeUpdate();

                    if (rowsDeleted > 0) {
                        // ✅ Reorder students ids from 1...n
                        String reorderQuery = """
                            WITH ordered AS (
                                SELECT id, ROW_NUMBER() OVER (ORDER BY id) AS new_id FROM students
                            )
                            UPDATE students SET id = ordered.new_id FROM ordered WHERE students.id = ordered.id;
                        """;
                        try (PreparedStatement reorderStmt = conn.prepareStatement(reorderQuery)) {
                            reorderStmt.execute();
                        }

                        // ✅ Reset sequence for students
                        String updateSeq = "SELECT setval(pg_get_serial_sequence('students', 'id'), (SELECT COALESCE(MAX(id), 0) FROM students), false)";
                        try (PreparedStatement seqStmt = conn.prepareStatement(updateSeq)) {
                            seqStmt.execute();
                        }

                        // ✅ Reset sequence for archive (optional but good practice)
                        String updateArchiveSeq = "SELECT setval(pg_get_serial_sequence('archive', 'id'), (SELECT COALESCE(MAX(id), 0) FROM archive), false)";
                        try (PreparedStatement archiveSeqStmt = conn.prepareStatement(updateArchiveSeq)) {
                            archiveSeqStmt.execute();
                        }

                        message.setText("Student archived successfully.");
                        message.setVisible(true);
                        loadStudentsFromDatabase();
                        table.refresh();
                    } else {
                        message.setText("No student found with the given ID.");
                        message.setVisible(true);
                    }
                }

            } catch (SQLException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                message.setText("Invalid ID format. Please enter a valid number.");
                message.setVisible(true);
            }
        } else {
            message.setText("No student selected.");
            message.setVisible(true);
        }
    }


   @FXML
   private void filterStudents() {
	   CreateConnection();
	    String selectedgroup = grp2.getValue();
	    
	    if (selectedgroup == null) return;

	    allStudents.clear();
	    
	    String query = "SELECT * FROM students"; // Fetch all students
	    try (Connection conn = DriverManager.getConnection(url, user, password);
	         PreparedStatement pstmt = conn.prepareStatement(query);
	         ResultSet rs = pstmt.executeQuery()) {

	        while (rs.next()) {
	            allStudents.add(new student(
	                rs.getInt("id"),
	                rs.getString("firstname"),
	                rs.getString("secondname"),
	                rs.getString("phonenumber"),
	                rs.getDate("startdate"),
	                rs.getString("group"),
	                rs.getString("payed"),
	                rs.getInt("lastUpdate")
	                
	            ));
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    
	    filteredStudents.clear();

	    for (student s : allStudents) {
	        if (s.getGroup().equals(selectedgroup)) {
	            filteredStudents.add(s);
	        }
	        
	    }
	    if(selectedgroup.equals("All")) {
	    	table.setItems(allStudents);
	    }else {
	    	table.setItems(filteredStudents);
	    }
	    
	}
    
    private void loadStudentsFromDatabase() {
    	CreateConnection(); // Ensure this method is correctly establishing a DB connection
   	  
    	studentList.clear();
        // Include 'id' in the main query
        String query = "SELECT id, firstname, secondname, phonenumber, startdate, \"group\", payed FROM students ";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

        	
        	 while (rs.next()) {
	                int id = rs.getInt("id"); // Fetch ID directly
	                String firstname = rs.getString("firstname");
	                String secondname = rs.getString("secondname");
	                String phonenumber = rs.getString("phonenumber");
	                Date startdate = rs.getDate("startdate");
	                String group = rs.getString("group");
	                String payed = rs.getString("payed");

                student s = new student(id, firstname, secondname, phonenumber,startdate , group, payed,0);
                
                // Add to the list
                studentList.add(s);
                
            }
        	

        } catch (SQLException e) {
        	
            e.printStackTrace();
            //error.setVisible(true); // Make the error text visible

        }

        // Use FilteredList for search functionality
        filteredList = new FilteredList<>(studentList, p -> true);
        table.setItems(studentList);
        id.setSortType(TableColumn.SortType.ASCENDING);  // تحديد الترتيب التصاعدي أولا
        table.getSortOrder().add(id);
        table.sort();
    }
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		id.setCellValueFactory(new PropertyValueFactory<>("id"));
        firstname.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        secondname.setCellValueFactory(new PropertyValueFactory<>("secondname"));
        phonenumber.setCellValueFactory(new PropertyValueFactory<>("phonenumber"));
        startdate.setCellValueFactory(cellData -> cellData.getValue().startdateProperty());
        group.setCellValueFactory(new PropertyValueFactory<>("group"));
        payed.setCellValueFactory(new PropertyValueFactory<>("payed"));

        // Fetch students data from the database and populate the table
        checkAndUpdateMonthlyPaymentStatus();
        loadStudentsFromDatabase();
        
        fnum.setTextFormatter(new TextFormatter<>(change -> 
        change.getControlNewText().length() <= 10 ? change : null
    ));
        fnum1.setTextFormatter(new TextFormatter<>(change -> 
        change.getControlNewText().length() <= 10 ? change : null
    ));
       
		    grp.getItems().addAll("A", "B", "C", "D","E","F","G","H","I","J","K", "L", "M", "N","O","P","Q","R","S","T","U", "V", "W", "X","Y","Z");  // Predefined group names
		    // Or, if you're fetching from a database, you can populate the ComboBox dynamically:
		    // fillGroupComboBox();
		    
		    // Fill ComboBox for payment status
		    py.getItems().addAll("Have Paid", "Not Paid");  // Predefined options for payment status
		    // Or if you have more statuses, add those values too.
		
		    grp1.getItems().addAll("A", "B", "C", "D","E","F","G","H","I","J","K", "L", "M", "N","O","P","Q","R","S","T","U", "V", "W", "X","Y","Z");
		    // Or, if you're fetching from a database, you can populate the ComboBox dynamically:
		    // fillGroupComboBox();
		    
		    // Fill ComboBox for payment status
		    py1.getItems().addAll("Have Paid", "Not Paid");  // Predefined options for payment status
		    // Or if you have more statuses, add those values too.
		    
		    grp2.getItems().addAll("All","A", "B", "C", "D","E","F","G","H","I","J","K", "L", "M", "N","O","P","Q","R","S","T","U", "V", "W", "X","Y","Z");	
	}
	
    
	
	@FXML
	private void clear() {
		Id.setText("");
		fn.setText("");
		ln.setText("");
		fnum.setText("");
		Id1.setText("");
		fn1.setText("");
		ln1.setText("");
		fnum1.setText("");
		message.setVisible(false);
		grp.setValue(null);
		py.setValue(null);
		grp1.setValue(null);
		grp2.setValue(null);
		py1.setValue(null);
		sd.setValue(null);
		sd1.setValue(null);
	}
}
