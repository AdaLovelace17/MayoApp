package application.ViewPackage;


import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class WelcomeViewPageController {
	   @FXML
	   public Button startButton; // This matches the fx:id in the FXML file
	 
	    private String url;
	 	private String user;
	 	private String password;
	 	
	    public void CreateConnection() {
		  url = "jdbc:postgresql://localhost:5432/school";
	      user = "postgres"; 
	      password = "Mouna1817";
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
}
