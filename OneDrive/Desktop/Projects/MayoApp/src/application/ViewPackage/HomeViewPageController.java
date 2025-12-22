package application.ViewPackage;


import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import dataPackage.student;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.print.PrinterJob;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HomeViewPageController extends WelcomeViewPageController {
	 	@FXML
	    public Button OperationsButton;
	 	@FXML
	 	public Button DisplayStudentsButton;// This matches the fx:id in the FXML file
	 	@FXML
	    public Button ArchivePageButton;
	 
	    @FXML
	    private TableView<student> table;
	    @FXML
	    private TableColumn<student, String> id;
	    @FXML
	    private TableColumn<student, String> firstname;
	    @FXML
	    private TableColumn<student, String> secondname;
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
	    private Button searchButton;
	    @FXML 
	    private Text error;
	    @FXML 
	    private Text message;
	    
	    private ObservableList<student> studentList = FXCollections.observableArrayList();
	    private FilteredList<student> filteredList;
	    private ArrayList ids= new ArrayList();
	    
	    private static String url;
		private static String user;
		private static String password;


	    @FXML
	    public void onOperationsButtonClick(ActionEvent event) {
	        try {
	            // Load the next page (e.g., HomePageView.fxml)
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("OperationsViewPage.fxml"));
	            Parent root = loader.load();

	            // Get the current stage
	            Stage currentStage = (Stage) OperationsButton.getScene().getWindow();

	            // Set the scene to the new page
	            Scene newScene = new Scene(root, 1000, 560); // Adjust size as needed
	            currentStage.setScene(newScene);
	            currentStage.setScene(newScene);
	            currentStage.setTitle("Operations on students Page");
	            currentStage.show();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	    

	    @FXML
	    public void onDisplayStudentsButtonClick(ActionEvent event) {
	        try {
	            // Load the next page (e.g., HomePageView.fxml)
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("DisplayStudents.fxml"));
	            Parent root = loader.load();

	            // Get the current stage
	            Stage currentStage = (Stage) DisplayStudentsButton.getScene().getWindow();

	            // Set the scene to the new page
	            Scene newScene = new Scene(root, 1000, 560); // Adjust size as needed
	            currentStage.setScene(newScene);
	            currentStage.setScene(newScene);
	            currentStage.setTitle("Displaying students Page");
	            currentStage.show();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	    

	    @FXML
	    public void onArchiveButtonClick(ActionEvent event) {
	        try {
	            // Load the next page (e.g., HomePageView.fxml)
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("ArchiveViewPage.fxml"));
	            Parent root = loader.load();

	            // Get the current stage
	            Stage currentStage = (Stage) ArchivePageButton.getScene().getWindow();

	            // Set the scene to the new page
	            Scene newScene = new Scene(root, 1000, 560); // Adjust size as needed
	            currentStage.setScene(newScene);
	            currentStage.setScene(newScene);
	            currentStage.setTitle("Archived Students Page");
	            currentStage.show();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	    
	    
	    @FXML
	    private void initialize() {
	        // Initialize table columns
	    	id.setCellValueFactory(new PropertyValueFactory<>("id"));
	        firstname.setCellValueFactory(new PropertyValueFactory<>("firstname"));
	        secondname.setCellValueFactory(new PropertyValueFactory<>("secondname"));
	        phonenumber.setCellValueFactory(new PropertyValueFactory<>("phonenumber"));
	        startdate.setCellValueFactory(cellData -> cellData.getValue().startdateProperty());
	        group.setCellValueFactory(new PropertyValueFactory<>("group"));
	        payed.setCellValueFactory(new PropertyValueFactory<>("payed"));
	   

	        // Fetch students data from the database and populate the table
	        //CreateConnection();
	        checkAndUpdateMonthlyPaymentStatus();
	        fetchStudentsFromDatabase();
	       
	    }
	    
	    public void CreateConnection() {
		      url = "jdbc:postgresql://localhost:5432/school";
	         user = "postgres"; 
	        password = "Mouna1817";
		}
	    
	    public void fetchStudentsFromDatabase() {
	        CreateConnection();

	        String selectQuery = "SELECT id, firstname, secondname, phonenumber, startdate, \"group\", payed, lastUpdate FROM students ";
	        String updateToNotPaid = "UPDATE students SET payed = 'Not Paid' WHERE id = ?";
	        String resetLastUpdate = "UPDATE students SET lastUpdate = 0 WHERE id = ?";

	        try (Connection conn = DriverManager.getConnection(url, user, password);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(selectQuery)) {

	            studentList.clear();

	            LocalDate today = LocalDate.now();
	            int todayDayOfMonth = today.getDayOfMonth();

	            while (rs.next()) {
	                int id = rs.getInt("id");
	                String firstname = rs.getString("firstname");
	                String secondname = rs.getString("secondname");
	                String phonenumber = rs.getString("phonenumber");
	                Date startdate = rs.getDate("startdate");
	                String group = rs.getString("group");
	                String payed = rs.getString("payed");
	                int lastUpdate = rs.getInt("lastUpdate");

	                int startDayOfMonth = startdate.toLocalDate().getDayOfMonth();

	                // Reset lastUpdate on new month day
	                if (startDayOfMonth == todayDayOfMonth && lastUpdate == 1) {
	                    try (PreparedStatement resetStmt = conn.prepareStatement(resetLastUpdate)) {
	                        resetStmt.setInt(1, id);
	                        resetStmt.executeUpdate();
	                        lastUpdate = 0;
	                    }
	                }

	                // Only auto-mark as NOT PAID if lastUpdate is 0
	                if (startDayOfMonth == todayDayOfMonth && "Have Paid".equalsIgnoreCase(payed) && lastUpdate == 0) {
	                    try (PreparedStatement updateStmt = conn.prepareStatement(updateToNotPaid)) {
	                        updateStmt.setInt(1, id);
	                        updateStmt.executeUpdate();
	                        payed = "Not Paid";
	                    }
	                }

	                student s = new student(id, firstname, secondname, phonenumber, startdate, group, payed, lastUpdate);
	                studentList.add(s);
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        filteredList = new FilteredList<>(studentList, p -> true);
	        table.setItems(studentList);
	        id.setSortType(TableColumn.SortType.ASCENDING);
	        table.getSortOrder().add(id);
	        table.sort();
	    }

	    // Handle the search button click
	    @FXML
	    private void handleSearch() {
	        String searchQuery = searchField.getText().toLowerCase(); // Make the search case-insensitive
	        studentList.clear(); // Clear the filtered list to avoid adding duplicates

	        // Split the search query by spaces into individual search parts
	        String[] searchParts = searchQuery.split("\\s+"); // Split by one or more spaces

	        // Re-fetch students from the database
	        CreateConnection();
	        String query = "SELECT id, firstname, secondname, phonenumber, startdate, \"group\", payed, lastUpdate FROM students";
	        try (Connection conn = DriverManager.getConnection(url, user, password);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(query)) {

	            boolean found = false;

	            while (rs.next()) {
	                int id = rs.getInt("id");
	                String firstname = rs.getString("firstname").toLowerCase(); // Convert to lower case for case-insensitive search
	                String secondname = rs.getString("secondname").toLowerCase();
	                String phonenumber = rs.getString("phonenumber");
	                Date startdate = rs.getDate("startdate");
	                String group = rs.getString("group");
	                String payed = rs.getString("payed");
	                int lastUpdate = rs.getInt("lastUpdate");

	                student s = new student(id, firstname, secondname, phonenumber, startdate, group, payed, lastUpdate);

	                // Check if search parts match first name or second name
	                boolean matches = false;

	                if (searchParts.length == 1) {
	                    // If only one search part, check both first name and second name
	                    matches = firstname.contains(searchParts[0]) || secondname.contains(searchParts[0]);
	                } else if (searchParts.length == 2) {
	                    // If two parts, check both possible orders: first-second and second-first
	                    matches = (firstname.contains(searchParts[0]) && secondname.contains(searchParts[1])) ||
	                              (firstname.contains(searchParts[1]) && secondname.contains(searchParts[0]));
	                }

	                if (matches) {
	                    studentList.add(s);  // Add the student to the list if it matches
	                    found = true;
	                }
	            }

	            if (!found) {
	                showErrorMessages("No students found matching the search query.");
	            } else {
	                message.setVisible(false); // Hide the error message if students are found
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	            showErrorMessages("Error occurred while searching for students.");
	        }

	        // Update the table with the filtered list
	        filteredList = new FilteredList<>(studentList, p -> true);
	        table.setItems(filteredList);
	    }

	    private void showErrorMessages(String messageText) {
	        message.setText(messageText);
	        error.setText(messageText);
	        error.setFill(Color.RED);
	        message.setFill(Color.RED);
	        error.setVisible(true);
	        message.setVisible(true); // Make the error message visible
	    }
	    
	 
	    	@FXML
	    	protected void exportToExcelAll() {
	    		CreateConnection();
	    		   String userDesktop = System.getProperty("user.home") + "\\Desktop";
	    	        String excelFilePath = userDesktop + "\\ExportedData.xlsx";

	            try (Connection conn = DriverManager.getConnection(url,user,password);
	                 Statement stmt = conn.createStatement();
	                 ResultSet rs = stmt.executeQuery("SELECT * FROM students"); // Modify table name
	                 XSSFWorkbook workbook = new XSSFWorkbook()) {

	                XSSFSheet sheet = workbook.createSheet("Students Data");
	                // Create "MaYo School of English" header
	                XSSFRow titleRow = sheet.createRow(0);
	                XSSFCell titleCell = titleRow.createCell(0);
	                titleCell.setCellValue("MaYo School of English");
	                titleCell.setCellStyle(createTitleStyle(workbook));
	                sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 25)); // Merge cells across the columns

	                XSSFRow subtitleRow = sheet.createRow(1);
	                XSSFCell subtitleCell = subtitleRow.createCell(0);
	                subtitleCell.setCellValue("Attendance Record | Group: All ");
	                subtitleCell.setCellStyle(createSubtitleStyle(workbook));
	                sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(1, 1, 0, 19)); // Merge cells across the columns

	                // Leave row 2 empty (this is now row 3 in the sheet)
	                XSSFRow emptyRow = sheet.createRow(2);

	                // Create header row for table starting from row 4
	                XSSFRow headerRow = sheet.createRow(3);
	                String[] columns = {"ID", "Name", "Surname", "Start Date", "Phone Number", "Group", "Status"};
	                CellStyle headerStyle = createHeaderStyle(workbook);

	                for (int i = 0; i < columns.length; i++) {
	                    XSSFCell cell = headerRow.createCell(i);
	                    cell.setCellValue(columns[i]);
	                    cell.setCellStyle(headerStyle);
	                }

	                // Populate data from database
	                int rowNum = 4;
	                while (rs.next()) {
	                    XSSFRow row = sheet.createRow(rowNum++);
	                    row.createCell(0).setCellValue(rs.getInt("id"));
	                    row.createCell(1).setCellValue(rs.getString("firstname"));
	                    row.createCell(2).setCellValue(rs.getString("secondname"));
	                    row.createCell(3).setCellValue(rs.getDate("startdate").toString());
	                    row.createCell(4).setCellValue(rs.getString("phonenumber"));
	                    row.createCell(5).setCellValue(rs.getString("group"));
	                    row.createCell(6).setCellValue(rs.getString("payed"));
	                    
	                    CellStyle redStyle = createRedStyle(workbook);
	                    
	                       if ("f".equals(rs.getString("payed"))) {
		                       for (int i = 0; i < columns.length; i++) {
		                           row.getCell(i).setCellStyle(redStyle);
		                       }
		                   }
	                }

	                // Auto-size columns
	                for (int i = 0; i < columns.length; i++) {
	                    sheet.autoSizeColumn(i);
	                }

	                // Shrink the empty columns (the big empty rectangles you marked in red)
	                for (int i = columns.length; i < 26; i++) {
	                    sheet.setColumnWidth(i, 500);
	                }


	                // Save Excel File
	                try (FileOutputStream fileOut = new FileOutputStream(new String(excelFilePath))) {
	                    workbook.write(fileOut);
	                }

	                System.out.println("Excel file exported successfully!");
	                error.setText("Excel file exported successfully! directory: "+excelFilePath);
	            	 error.setFill(Color.GREEN);
	                 error.setVisible(true);
	                System.out.println("Current directory: " + System.getProperty("user.dir"));


	            } catch (Exception ex) {
	                ex.printStackTrace();
	            }
	        }

	        protected CellStyle createTitleStyle(XSSFWorkbook workbook) {
	            CellStyle style = workbook.createCellStyle();
	            XSSFFont font = workbook.createFont();
	            font.setColor(IndexedColors.RED.getIndex()); // Set red color
	            font.setBold(true);
        	    font.setFontHeightInPoints((short) 15);
	            style.setFont(font);
	            style.setAlignment(HorizontalAlignment.RIGHT);
	            // Add more styling properties if needed
	            return style;
	        }

	        // Method to create subtitle style with blue color for "Attendance Record"
	        protected CellStyle createSubtitleStyle(XSSFWorkbook workbook) {
	            CellStyle style = workbook.createCellStyle();
	            XSSFFont font = workbook.createFont();
	            font.setColor(IndexedColors.BLUE.getIndex()); // Set blue color
	            font.setBold(true);
        	    font.setFontHeightInPoints((short) 12);
	            style.setFont(font);
	            style.setAlignment(HorizontalAlignment.LEFT);
	            // Add more styling properties if needed
	            return style;
	        }
	        protected CellStyle createHeaderStyle(XSSFWorkbook workbook) {
	        	   CellStyle style = workbook.createCellStyle();
	        	    XSSFFont font = workbook.createFont();
	        	    font.setBold(true);
	        	    font.setFontHeightInPoints((short) 12);
	        	    style.setFont(font);
	        	    style.setAlignment(HorizontalAlignment.CENTER);
	        	    return style; // Return the created style
	        }
	        
	        private CellStyle createRedStyle(XSSFWorkbook workbook) {
	     	    CellStyle style = workbook.createCellStyle();
	     	    XSSFFont font = workbook.createFont();
	            font.setColor(IndexedColors.WHITE.getIndex()); // Set red color
	            font.setBold(true);
	            style.setFont(font);
	     	    style.setFillForegroundColor(IndexedColors.RED.getIndex());
	     	    style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	     	    return style;
	     	}

		   
	        public static void checkAndUpdateMonthlyPaymentStatus() {
	            String url = "jdbc:postgresql://localhost:5432/school";
	            String user = "postgres";
	            String password = "Mouna1817";
	            
	            String syncLastUpdateToHavePaidSQL = "UPDATE students "
	                    + "SET lastUpdate = 1 "
	                    + "WHERE payed = 'Have Paid'";
	            
	            String updateExpiredSQL = "UPDATE students "
	                    + "SET payed = 'Not Paid' "
	                    + "WHERE lastUpdate = 0 "
	                    + "AND DATE_TRUNC('day', startdate) + INTERVAL '1 month' = CURRENT_DATE";
	            

	            String syncLastUpdateToNotPaidSQL = "UPDATE students "
	                    + "SET lastUpdate = 0 "
	                    + "WHERE DATE_TRUNC('day', startdate) + INTERVAL '1 month' - INTERVAL '2 day' = CURRENT_DATE";

	       

	            try (Connection conn = DriverManager.getConnection(url, user, password);
	                 PreparedStatement pstmt1 = conn.prepareStatement(updateExpiredSQL);
	                 PreparedStatement pstmt2 = conn.prepareStatement(syncLastUpdateToNotPaidSQL);
	                 PreparedStatement pstmt3 = conn.prepareStatement(syncLastUpdateToHavePaidSQL)) {

	                int rows1 = pstmt1.executeUpdate();
	                int rows2 = pstmt2.executeUpdate();
	                int rows3 = pstmt3.executeUpdate();

	                System.out.println("Expired payments updated for " + rows1 + " student(s).");
	                System.out.println("Synced lastUpdate=0 for 'Not Paid' students: " + rows2);
	                System.out.println("Synced lastUpdate=1 for 'Have Paid' students: " + rows3);

	            } catch (SQLException e) {
	                e.printStackTrace();
	            }
	        }


}