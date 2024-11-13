package pl.polsl.lab.ms306698.reservatioapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The main application class for the Reservatio application.
 * This class extends the JavaFX Application class and serves
 * as the entry point for the application.
 * <p>
 * It loads the initial user interface from an FXML file and sets up
 * the primary stage for the application.
 * </p>
 * 
 * @author ms306698
 */
public class App extends Application {

    /**
     * The main entry point for the JavaFX application.
     * This method is called when the application is launched.
     *
     * @param stage the primary stage for this application,
     *              onto which the application scene can be set.
     */
    @Override
    public void start(Stage stage) {
        try {
            // Load the FXML file for the welcome panel
            Parent root = FXMLLoader.load(getClass().getResource("/pl/polsl/lab/ms306698/reservatioapp/WelcomePanel.fxml"));
            
            // Create a scene with the loaded layout
            Scene scene = new Scene(root, 360, 160);
            
            // Set the scene to the stage and set the title
            stage.setScene(scene);
            stage.setTitle("Welcome to Reservatio");
            
            // Show the stage to the user
            stage.show();
        } catch (Exception e) {
            // Print the stack trace if an error occurs while loading the FXML
            e.printStackTrace();
        }
    }

    /**
     * The main method for launching the application.
     *
     * @param args command-line arguments (not used).
     */
    public static void main(String[] args) {
        launch(args);
    }
}
