package application.ViewPackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import dataPackage.student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ArchiveViewPageController {
	@FXML
	public Button OperationsButton;
	@FXML
	public Button DisplayStudentsButton;
	@FXML
	public Button ArchivePageButton;
	@FXML
	public Button startButton;

	@FXML
	private TableView<student> ArchiveTable; // Assuming this is your archive table in SceneBuilder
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
	private TextField Id1;
	@FXML
	private Button searchButton;
	
	@FXML
	private Text message;

	private FilteredList<student> filteredList;

	private static String url;
	private static String user;
	private static String password;

	ObservableList<student> archiveList = FXCollections.observableArrayList();

	public void CreateConnection() {
	    url = "jdbc:postgresql://localhost:5432/school";
	    user = "postgres";
	    password = "Mouna1817";
	}

	@FXML
	public void loadArchiveStudents() {
	    archiveList.clear();

	    String query = "SELECT id, firstname, secondname, phonenumber, startdate, \"group\", payed FROM archive ";
	    CreateConnection();

	    try (Connection conn = DriverManager.getConnection(url, user, password);
	         Statement stmt = conn.createStatement();
	         ResultSet rs = stmt.executeQuery(query)) {

	        while (rs.next()) {
	            int id = rs.getInt("id");
	            String firstname = rs.getString("firstname");
	            String secondname = rs.getString("secondname");
	            String phonenumber = rs.getString("phonenumber");
	            Date startdate = rs.getDate("startdate");
	            String group = rs.getString("group");
	            String payed = rs.getString("payed");

	            student s = new student(id, firstname, secondname, phonenumber, startdate, group, payed, 0);
	            archiveList.add(s);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();

	    }

	    ArchiveTable.setItems(archiveList);
	}

	@FXML
	private void initialize() {
	    id.setCellValueFactory(new PropertyValueFactory<>("id"));
	    firstname.setCellValueFactory(new PropertyValueFactory<>("firstname"));
	    secondname.setCellValueFactory(new PropertyValueFactory<>("secondname"));
	    phonenumber.setCellValueFactory(new PropertyValueFactory<>("phonenumber"));
	    startdate.setCellValueFactory(new PropertyValueFactory<>("startdate"));
	    group.setCellValueFactory(new PropertyValueFactory<>("group"));
	    payed.setCellValueFactory(new PropertyValueFactory<>("payed"));

	    loadArchiveStudents();
	}

	    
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
    private void handleSearch() {
        String searchQuery = searchField.getText().toLowerCase(); // Make the search case-insensitive
        archiveList.clear(); // Clear the filtered list to avoid adding duplicates

        // Split the search query by spaces into individual search parts
        String[] searchParts = searchQuery.split("\\s+"); // Split by one or more spaces

        // Re-fetch students from the database
        CreateConnection();
        String query = "SELECT id, firstname, secondname, phonenumber, startdate, \"group\", payed, lastUpdate FROM archive";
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
                    archiveList.add(s);  // Add the student to the list if it matches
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
        filteredList = new FilteredList<>(archiveList, p -> true);
        ArchiveTable.setItems(filteredList);
    }

    private void showErrorMessages(String messageText) {
        message.setText(messageText);
        message.setFill(Color.RED);
        message.setVisible(true); // Make the error message visible
    }
    @FXML
    public void onStartButtonClick(ActionEvent event) {
        CreateConnection();
        try {
            // Load the next page (e.g., HomePageView.fxml)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("HomePageView.fxml"));
            Parent root = loader.load();

            // Get the current stage
            Stage currentStage = (Stage) startButton.getScene().getWindow();

            // Set the scene to the new page
            Scene newScene = new Scene(root, 1000, 560); // Adjust size as needed
            currentStage.setScene(newScene);
            currentStage.setTitle("Home Page");
            currentStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    
    @FXML
    private void UnarchiveStudent() {
        String iD = Id1.getText().trim();

        if (iD.isEmpty()) {
            message.setText("No ID entered.");
            message.setVisible(true);
            return;
        }

        CreateConnection();
        student selectedStudent = ArchiveTable.getSelectionModel().getSelectedItem();

        if (selectedStudent != null) {
            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                int studentId = Integer.parseInt(iD);

                // 1️⃣ Insert into students (exclude id)
                String insertSQL = """
                    INSERT INTO students (firstname, secondname, phonenumber, startdate, "group", payed, lastUpdate)
                    SELECT firstname, secondname, phonenumber, startdate, "group", payed, lastUpdate
                    FROM archive WHERE id = ?;
                """;

                try (PreparedStatement insertStmt = conn.prepareStatement(insertSQL)) {
                    insertStmt.setInt(1, studentId);
                    insertStmt.executeUpdate();
                }

                // 2️⃣ Delete from archive
                String deleteQuery = "DELETE FROM archive WHERE id = ?";
                try (PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery)) {
                    deleteStmt.setInt(1, studentId);
                    int rowsDeleted = deleteStmt.executeUpdate();

                    if (rowsDeleted > 0) {

                        // 3️⃣ Reset students ids 1..n
                        String reorderStudents = """
                            WITH ordered AS (
                                SELECT id, ROW_NUMBER() OVER (ORDER BY id) AS new_id FROM students
                            )
                            UPDATE students SET id = ordered.new_id FROM ordered WHERE students.id = ordered.id;
                        """;
                        try (Statement stmt = conn.createStatement()) {
                            stmt.execute(reorderStudents);
                        }

                        // 4️⃣ Reset students sequence
                        String resetSeqStudents = "SELECT setval(pg_get_serial_sequence('students', 'id'), COALESCE(MAX(id), 0)) FROM students";
                        try (Statement stmt = conn.createStatement()) {
                            stmt.execute(resetSeqStudents);
                        }

                        // 5️⃣ Reset archive ids 1..n (optional)
                        String reorderArchive = """
                            WITH ordered AS (
                                SELECT id, ROW_NUMBER() OVER (ORDER BY id) AS new_id FROM archive
                            )
                            UPDATE archive SET id = ordered.new_id FROM ordered WHERE archive.id = ordered.id;
                        """;
                        try (Statement stmt = conn.createStatement()) {
                            stmt.execute(reorderArchive);
                        }

                        // 6️⃣ Reset archive sequence
                        String resetSeqArchive = "SELECT setval(pg_get_serial_sequence('archive', 'id'), COALESCE(MAX(id), 0)) FROM archive";
                        try (Statement stmt = conn.createStatement()) {
                            stmt.execute(resetSeqArchive);
                        }

                        message.setText("Student unarchived successfully.");
                        message.setVisible(true);
                        loadArchiveStudents();
                        ArchiveTable.refresh();
                    } else {
                        message.setText("No student found with the given ID in archive.");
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
	protected void exportToExcelAll() {
		CreateConnection();
		   String userDesktop = System.getProperty("user.home") + "\\Desktop";
	        String excelFilePath = userDesktop + "\\ExportedData.xlsx";

        try (Connection conn = DriverManager.getConnection(url,user,password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM archive"); // Modify table name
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
            message.setText("Excel file exported successfully! directory: "+excelFilePath);
            message.setFill(Color.GREEN);
            message.setVisible(true);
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

    @FXML
	private void clear() {
		Id1.setText("");
		message.setVisible(false);
		
	}
   
}
