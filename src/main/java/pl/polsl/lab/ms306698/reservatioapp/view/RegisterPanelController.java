package pl.polsl.lab.ms306698.reservatioapp.view;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;
import pl.polsl.lab.ms306698.reservatioapp.exceptions.FileNotFoundException;
import pl.polsl.lab.ms306698.reservatioapp.model.User;
import pl.polsl.lab.ms306698.reservatioapp.model.UserList;

/**
 * Controller for the registration panel in the Reservatio application.
 * Handles user interactions for account registration, including
 * input validation and transitioning to the hotel list view upon successful registration.
 * <p>
 * This class initializes the registration interface, sets up tooltips,
 * manages keyboard shortcuts, and processes user registration requests.
 * </p>
 * 
 * @author ms306698
 */
public class RegisterPanelController implements Initializable {

    private UserList userList;

    @FXML
    private TextField loginField;

    @FXML
    private TextField passwordField;

    @FXML
    private TextField passwordFieldTwo;

    @FXML
    private Label userExistsLabel;

    @FXML
    private Label passwordsNotEqual;

    @FXML
    private Button registerButton;

    /**
     * Initializes the controller by loading the user list from a file.
     * Prompts the user for the file name if the file is not found.
     *
     * @param url the location used to resolve relative paths for the root object,
     *            or null if the location is not known
     * @param rb  the resources used to localize the root object,
     *            or null if the root object was not localized
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        boolean wrongFileName = true;
        while (wrongFileName) {
            try {
                this.userList = new UserList("UserList.txt");
                break;
            } catch (FileNotFoundException e) {
                TextInputDialog dialog = new TextInputDialog();
                dialog.setTitle("File with User List not Found!");
                dialog.setHeaderText("Enter file name");
                dialog.setContentText("File name: ");

                Optional<String> result = dialog.showAndWait();
            }
        }

        addTooltips();
        addContextDescriptions();

        Platform.runLater(this::setupKeyboardShortcuts);
    }

    /**
     * Adds tooltips to input fields and buttons for better user guidance.
     */
    private void addTooltips() {
        loginField.setTooltip(new Tooltip("Enter your desired username"));
        passwordField.setTooltip(new Tooltip("Enter your password"));
        passwordFieldTwo.setTooltip(new Tooltip("Re-enter your password to confirm"));
        registerButton.setTooltip(new Tooltip("Click to register a new account"));
    }

    /**
     * Adds accessible descriptions for UI elements to enhance accessibility.
     */
    private void addContextDescriptions() {
        loginField.setAccessibleText("Username input field");
        passwordField.setAccessibleText("Password input field");
        passwordFieldTwo.setAccessibleText("Password confirmation field");
        registerButton.setAccessibleText("Register button to create new account");
        userExistsLabel.setAccessibleText("Error message: User already exists");
        passwordsNotEqual.setAccessibleText("Error message: Passwords do not match");
    }

    /**
     * Sets up keyboard shortcuts for navigating the registration form.
     * Provides shortcuts for focusing on input fields and clicking the register button.
     */
    private void setupKeyboardShortcuts() {
        // Ctrl + U to focus on login field
        KeyCombination loginShortcut = new KeyCodeCombination(KeyCode.U, KeyCombination.CONTROL_DOWN);
        loginField.getScene().getAccelerators().put(loginShortcut, () -> loginField.requestFocus());

        // Ctrl + P to focus on password field
        KeyCombination passwordShortcut = new KeyCodeCombination(KeyCode.P, KeyCombination.CONTROL_DOWN);
        passwordField.getScene().getAccelerators().put(passwordShortcut, () -> passwordField.requestFocus());

        // Ctrl + Shift + P to focus on password confirmation field
        KeyCombination passwordConfirmShortcut = new KeyCodeCombination(KeyCode.P, KeyCombination.CONTROL_DOWN, KeyCombination.SHIFT_DOWN);
        passwordFieldTwo.getScene().getAccelerators().put(passwordConfirmShortcut, () -> passwordFieldTwo.requestFocus());

        // Ctrl + R to click the register button
        KeyCombination registerShortcut = new KeyCodeCombination(KeyCode.R, KeyCombination.CONTROL_DOWN);
        registerButton.getScene().getAccelerators().put(registerShortcut, () -> registerButton.fire());
    }

    /**
     * Handles the registration of a new user when the register button is clicked.
     * Validates input, checks if the user already exists, and registers the new user.
     *
     * @param event the event that triggered this method
     */
    @FXML
    private void registerNewUser(ActionEvent event) {
        String username = loginField.getText();
        String password = passwordField.getText();

        if (!passwordFieldTwo.getText().equals(password)) {
            userExistsLabel.setVisible(false);
            passwordsNotEqual.setVisible(true);
        } else if (userList.getUser(username) != null || username.isEmpty() || password.isEmpty()) {
            passwordsNotEqual.setVisible(false);
            userExistsLabel.setVisible(true);
        } else {
            userList.addToUserList(new User(username, password));
            switchToHotelListView(username);
        }
    }

    /**
     * Switches the view to the hotel list after successful registration.
     * Loads the hotel list view and updates the current user in the controller.
     *
     * @param givenUsername the username of the newly registered user
     */
    private void switchToHotelListView(String givenUsername) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pl/polsl/lab/ms306698/reservatioapp/HotelListView.fxml"));
            Parent newRoot = loader.load();

            HotelListViewController hotelListViewController = loader.getController();
            if (hotelListViewController != null) {
                hotelListViewController.setCurrentUser(userList.getUser(givenUsername));
                hotelListViewController.refreshLabels();
            }

            Stage currentStage = (Stage) registerButton.getScene().getWindow();
            currentStage.setScene(new Scene(newRoot));
            currentStage.setTitle("Hotel List");
            currentStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to load the Hotel List view: " + e.getMessage());
        }
    }
}
