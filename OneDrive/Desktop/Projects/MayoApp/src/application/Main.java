package application;
	
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import application.ViewPackage.CreateTableStudents;
import application.ViewPackage.HomeViewPageController;
import application.ViewPackage.PaymentScheduler;
import application.ViewPackage.PostgreSQLConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;


public class Main extends Application  {
	@Override
	public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ViewPackage/WelcomePageView.fxml"));
        PostgreSQLConnection conn = new PostgreSQLConnection();
        CreateTableStudents student = new CreateTableStudents();

      
        conn.connectTodataBase();
        conn.CreateDateBase();
        student.CreateArchive();
        student.CreateStudents();
        //student.InsertStudents();
        // Load the root node from the FXML file
        System.out.println("Starting Payment Status Check...");
        PaymentScheduler.startScheduler(); // Ensure this actually runs

        
        Parent root = loader.load();
        primaryStage.getIcons().add(new Image("images/icon.png"));
        // Set the scene
        Scene scene = new Scene(root);
        primaryStage.setResizable(false);
        // Configure the stage
        primaryStage.setTitle("Welcome Page");
        primaryStage.setScene(scene);
        primaryStage.show();
       
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
