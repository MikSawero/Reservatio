package pl.polsl.lab.ms306698.reservatioapp.view;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

/**
 * Controller for the welcome panel of the Reservatio application.
 * <p>
 * This class handles the initialization of the welcome screen, including setting
 * up tooltips, keyboard shortcuts, and scene transitions to the login and
 * registration panels.
 * </p>
 * 
 * @author sawic
 */
public class WelcomePanelController implements Initializable {

    @FXML
    private Button loginButton;   // Matches the fx:id in FXML
    @FXML
    private Button registerButton; // Matches the fx:id in FXML

    /**
     * Initializes the welcome panel by setting up tooltips,
     * accessible text for UI elements, and keyboard shortcuts.
     *
     * @param url the location used to resolve relative paths for the root object,
     *            or null if the location is not known
     * @param rb  the resources used to localize the root object, or null if
     *            the root object was not localized
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setupTooltips();
        setupAccessibleText();
        
        Platform.runLater(this::setupKeyboardShortcuts);
    }
    
    /**
     * Sets up tooltips for the login and register buttons to provide
     * additional information when the user hovers over them.
     */
    private void setupTooltips() {
        loginButton.setTooltip(new Tooltip("Click to log in to your account"));
        registerButton.setTooltip(new Tooltip("Click to create a new account"));
    }

    /**
     * Sets up accessible text descriptions for the buttons to improve
     * accessibility for users with assistive technologies.
     */
    private void setupAccessibleText() {
        loginButton.setAccessibleText("Login Button");
        registerButton.setAccessibleText("Register Button");
    }

    /**
     * Sets up keyboard shortcuts for the login and register buttons to enhance
     * user experience by allowing quick access through keyboard combinations.
     */
    private void setupKeyboardShortcuts() {
        // Shortcut for the login button (Ctrl + L)
        KeyCombination loginShortcut = new KeyCodeCombination(KeyCode.L, KeyCombination.CONTROL_DOWN);
        loginButton.getScene().getAccelerators().put(loginShortcut, () -> loginButton.fire());

        // Shortcut for the register button (Ctrl + R)
        KeyCombination registerShortcut = new KeyCodeCombination(KeyCode.R, KeyCombination.CONTROL_DOWN);
        registerButton.getScene().getAccelerators().put(registerShortcut, () -> registerButton.fire());
    }

    /**
     * Handles the action when the login button is clicked.
     * Switches the scene to the login panel.
     *
     * @param event the action event triggered by the login button
     */
    @FXML
    private void handleLoginButton(ActionEvent event) {
        switchScene("/pl/polsl/lab/ms306698/reservatioapp/LoginPanel.fxml");
    }

    /**
     * Handles the action when the register button is clicked.
     * Switches the scene to the registration panel.
     *
     * @param event the action event triggered by the register button
     */
    @FXML
    private void handleRegisterButton(ActionEvent event) {
        switchScene("/pl/polsl/lab/ms306698/reservatioapp/RegisterPanel.fxml");
    }

    /**
     * Switches the current scene to the specified FXML file.
     *
     * @param fxmlFile the path to the FXML file representing the new scene
     */
    private void switchScene(String fxmlFile) {
        try {
            Parent newRoot = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage currentStage = (Stage) loginButton.getScene().getWindow();
            Scene newScene = new Scene(newRoot);
            currentStage.setScene(newScene);
            currentStage.setTitle("Reservatio");
            currentStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
