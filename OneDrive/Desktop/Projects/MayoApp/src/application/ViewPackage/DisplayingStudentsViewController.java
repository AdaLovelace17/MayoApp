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
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javax.print.DocFlavor.URL;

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
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class DisplayingStudentsViewController  extends HomeViewPageController implements Initializable{
	@FXML
    private  TableView<student> table;
    @FXML
    private  TableColumn<student, String> id;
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
    private TextField Id,fn, ln,fnum,grp,py,Id1;
    @FXML
    private Button searchButton;
    @FXML
    private DatePicker sd;
    @FXML
    private ComboBox<String> statusCombo;
    @FXML
    private ComboBox<String> groupCombo;
    @FXML
    private Text error;
   
    private  ObservableList<student> studentList = FXCollections.observableArrayList();
    private FilteredList<student> filteredList;
    private ObservableList<student> allStudents = FXCollections.observableArrayList();
    private ObservableList<student> filteredStudents = FXCollections.observableArrayList();
    private ObservableList<student> filteredStudentsHavePaid = FXCollections.observableArrayList();
    private ObservableList<student> filteredStudentsNotPaid = FXCollections.observableArrayList();
    private ArrayList IdList=new ArrayList();
    
    private String url;
 	private String user;
 	private  String password;
 	private String selectedgrp ="";
 

    public  void loadStudentsFromDatabase() {
    	CreateConnection(); // Ensure this method is correctly establishing a DB connection
    	   String updateSQL = "UPDATE students SET payed = 'Not Paid' WHERE EXTRACT(DAY FROM startdate) =? AND payed != 'Have Paid'";

	        try (Connection conn = DriverManager.getConnection(url, user, password);
	             PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {

	            // Get the current date
	            int currentDay = LocalDate.now().getDayOfMonth();
	            pstmt.setInt(1, currentDay);// Set the current date

	            int rowsAffected = pstmt.executeUpdate();
	            System.out.println("Payment status updated for " + rowsAffected + " students.");

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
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
        id.setSortType(TableColumn.SortType.ASCENDING);  
        table.getSortOrder().add(id);
        table.sort();
    }
	@Override
	public void initialize(java.net.URL arg0, ResourceBundle arg1) {
		
		id.setCellValueFactory(new PropertyValueFactory<>("id"));
        firstname.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        secondname.setCellValueFactory(new PropertyValueFactory<>("secondname"));
        phonenumber.setCellValueFactory(new PropertyValueFactory<>("phonenumber"));
        startdate.setCellValueFactory(cellData -> cellData.getValue().startdateProperty());
        group.setCellValueFactory(new PropertyValueFactory<>("group"));
        payed.setCellValueFactory(new PropertyValueFactory<>("payed"));
        checkAndUpdateMonthlyPaymentStatus();
        loadStudentsFromDatabase();
		if (statusCombo != null || groupCombo != null ) {
            ObservableList<String> filterOptions = FXCollections.observableArrayList(
                "All", 
                "Have Paid", 
                "Not Paid"            );
            ObservableList<String> groupOptions = FXCollections.observableArrayList();
            
            	groupOptions.add("All");
            	groupOptions.add("A");
                groupOptions.add("B");
                groupOptions.add("C");
                groupOptions.add("D");
                groupOptions.add("E");
                groupOptions.add("F");
                groupOptions.add("G");
                groupOptions.add("H");
                groupOptions.add("I");
                groupOptions.add("J");
                groupOptions.add("K");
                groupOptions.add("L");
                groupOptions.add("M");
                groupOptions.add("N");
                groupOptions.add("O");
                groupOptions.add("P");
                groupOptions.add("Q");
                groupOptions.add("R");
                groupOptions.add("S");
                groupOptions.add("T");
                groupOptions.add("U");
                groupOptions.add("V");
                groupOptions.add("W");
                groupOptions.add("X");
                groupOptions.add("Y");
                groupOptions.add("Z");
                      

            statusCombo.setItems(filterOptions);
            statusCombo.setValue("Status"); // Set default selection
            groupCombo.setItems(groupOptions);
            groupCombo.setValue("Groups"); // Set default selection
        } else {
            System.out.println("statusCombo is NULL. Check your FXML ID and @FXML annotation.");
        }
		
	} 	
 	
    public void CreateConnection() {
	      url = "jdbc:postgresql://localhost:5432/school";
     user = "postgres"; 
    password = "Mouna1817";
	}
    
 	@FXML
 	private void filterStudentsStatus() {
 		CreateConnection();
  	    String selectedStatus =statusCombo.getValue();
 	    String B = "";
  	    //Boolean Selected;
 	  if (selectedStatus == null) return;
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
 		filteredStudentsHavePaid.clear();
	    filteredStudentsNotPaid.clear();
 	    if(!selectedgrp.equals("All") && !selectedgrp.equals("")) {

 	    for (student s : allStudents) {
 	        if (s.getGroup().equals(selectedgrp) && s.isPayed().equals("Have Paid") && selectedStatus.equals("Have Paid")) {
	 	        	B="t";
 	            filteredStudentsHavePaid.add(s);
 	        }else if(s.getGroup().equals(selectedgrp) && s.isPayed().equals("Not Paid") && selectedStatus.equals("Not Paid")) {
	 	        	B="f";
 	        	filteredStudentsNotPaid.add(s);
 	        }
 	        
 	    }}else {
 	    	//table.setItems(allStudents);
 	    	filteredStudentsHavePaid.clear();
 	    	filteredStudentsNotPaid.clear();
 	    	  // If "All" groups are selected, apply only status filtering
 	        for (student s : allStudents) {
 	            if (s.isPayed().equals("Have Paid") && selectedStatus.equals("Have Paid")) {
	 	        	B="t";
 	                filteredStudentsHavePaid.add(s);
 	            } else if (s.isPayed().equals("Not Paid") && selectedStatus.equals("Not Paid")) {
	 	        	B="f";
 	                filteredStudentsNotPaid.add(s);
 	            }
 	        }
 	    	}
 	    
 	    
 	    if (selectedStatus.equals("All") &&  !selectedgrp.equals("") && !selectedgrp.equals("All")){
	    	filteredStudents.clear();
	    	for (student s : allStudents) {
	 	        if (s.getGroup().equals(selectedgrp)) {
	 	        	filteredStudents.add(s);
	 	        }
	    	}
	    	table.setItems(filteredStudents);
	    }
 	    
	   if(selectedStatus.equals("All") && (!selectedgrp.equals("") || !selectedgrp.equals("All"))) {
		   filteredStudents.clear();
		   for (student s : allStudents) {
	 	        	filteredStudents.add(s);
	    	}
	    	table.setItems(filteredStudents);
	    }
	   
 	   if(B.equals("t")) {
    		table.setItems(filteredStudentsHavePaid);
    	}else if(B.equals("f")) {
    		table.setItems(filteredStudentsNotPaid); // or any other list
    		Scene scene = table.getScene();

    		table.setRowFactory(tv -> new TableRow<student>() {
    		    @Override
    		    protected void updateItem(student student, boolean empty) {
    		        super.updateItem(student, empty);

    		        if (empty || student == null) {
    		            setStyle(""); // Reset style for empty rows
    		        } else {
    		            if (student.isPayed().equals("Not Paid")) {
    		                setStyle("-fx-background-color: #e74c3c; "); // Light Red for unpaid
    		            } else {
    		                setStyle("-fx-background-color: #2ecc71;"); // Light Green for paid
    		            }
    		        }
    		    }
    		});
    		table.refresh(); // Force UI update


    		   
    		        	
    		            		
    		
    	}else {
    		table.setItems(filteredStudents);
    	}		 
 	}
 	
    @FXML
    private void filterStudentsGroup() {
 	   CreateConnection();
 	    String selectedgroup =groupCombo.getValue();
 	   selectedgrp= selectedgroup;
 	    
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
    
   
 	@FXML
	private void exportToExcel() {
		CreateConnection();
		   String userDesktop = System.getProperty("user.home") + "\\Desktop";
	        String excelFilePath = userDesktop + "\\Group_"+selectedgrp+"_Data.xlsx";
	        if(selectedgrp.equals("") || selectedgrp.equals("All")){
	        	
	        	exportAll();

	        }else {
	        try (Connection conn = DriverManager.getConnection(url, user, password);
	                Statement stmt = conn.createStatement()) {

	               // Modify the SQL query to filter by the selected group
	               String sqlQuery = "SELECT * FROM students WHERE \"group\" = ?";
	               
	               try (PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {
	                   pstmt.setString(1, selectedgrp);  // Set the selected group in the query
	                   ResultSet rs = pstmt.executeQuery();

	                   XSSFWorkbook workbook = new XSSFWorkbook();
	                   XSSFSheet sheet = workbook.createSheet("Students Data");

	                   // Create header rows
	                   XSSFRow titleRow = sheet.createRow(0);
	                   XSSFCell titleCell = titleRow.createCell(0);
	                   titleCell.setCellValue("MaYo School of English");
	                   titleCell.setCellStyle(createTitleStyle(workbook));
	                   sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 13)); // Merge cells

	                   XSSFRow subtitleRow = sheet.createRow(1);
	                   XSSFCell subtitleCell = subtitleRow.createCell(0);
	                   subtitleCell.setCellValue("Attendance Record | Group: " + selectedgrp);
	                   subtitleCell.setCellStyle(createSubtitleStyle(workbook));
	                   sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(1, 1, 0, 19));

	                   // Create header row for table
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

	                   // Save Excel File
	                   try (FileOutputStream fileOut = new FileOutputStream(excelFilePath)) {
	                       workbook.write(fileOut);
	                   }

	                   System.out.println("Excel file exported successfully!");
	                   error.setText("Excel file exported successfully! directory: " + excelFilePath);
	                   error.setFill(Color.GREEN);
	                   error.setVisible(true);
	                   System.out.println("Current directory: " + System.getProperty("user.dir"));

	               } catch (SQLException e) {
	                   e.printStackTrace();
	               }

	           } catch (Exception ex) {
	               ex.printStackTrace();  	   
	           }   
	        }
	        
	           
	        
	       }
 	
 	@FXML
 	private void exportAll() {
 	    CreateConnection();
 	    String userDesktop = System.getProperty("user.home") + "\\Desktop";
 	    String excelFilePath = userDesktop + "\\All_Students_Data.xlsx";

 	    try (Connection conn = DriverManager.getConnection(url, user, password);
 	         Statement stmt = conn.createStatement()) {

 	        // SQL query to fetch all students data
 	        String sqlQuery = "SELECT * FROM students";
 	        ResultSet rs = stmt.executeQuery(sqlQuery);

 	        XSSFWorkbook workbook = new XSSFWorkbook();
 	        XSSFSheet sheet = workbook.createSheet("All Students Data");

 	        // Create header rows
 	        XSSFRow titleRow = sheet.createRow(0);
 	        XSSFCell titleCell = titleRow.createCell(0);
 	        titleCell.setCellValue("MaYo School of English");
 	        titleCell.setCellStyle(createTitleStyle(workbook));
 	        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 25)); // Merge cells

 	        XSSFRow subtitleRow = sheet.createRow(1);
 	        XSSFCell subtitleCell = subtitleRow.createCell(0);
 	        subtitleCell.setCellValue("Attendance Record | All Groups");
 	        subtitleCell.setCellStyle(createSubtitleStyle(workbook));
 	        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(1, 1, 0, 19));

 	        // Create header row for table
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

 	            // Apply red style for unpaid students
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
 	        try (FileOutputStream fileOut = new FileOutputStream(excelFilePath)) {
 	            workbook.write(fileOut);
 	        }

 	        System.out.println("Excel file exported successfully!");
 	        error.setText("Excel file exported successfully! directory: " + excelFilePath);
 	        error.setFill(Color.GREEN);
 	        error.setVisible(true);
 	        System.out.println("Current directory: " + System.getProperty("user.dir"));

 	    } catch (SQLException e) {
 	        e.printStackTrace();
 	    } catch (IOException e) {
 	        e.printStackTrace();
 	    }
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
}
