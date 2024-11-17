package pl.polsl.lab.ms306698.reservatioapp.view;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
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
import pl.polsl.lab.ms306698.reservatioapp.model.User;
import pl.polsl.lab.ms306698.reservatioapp.model.UserList;

/**
 * Controller for the login panel in the Reservatio application.
 * Handles user authentication by validating login credentials
 * and managing the transition to the hotel list view upon successful login.
 * 
 * <p>
 * This class is responsible for initializing the login interface, 
 * setting up tooltips, accessible text, and keyboard shortcuts,
 * as well as processing the login attempts of users.
 * </p>
 * 
 * @author ms306698
 */
public class LoginPanelController implements Initializable {

    private UserList userList;

    @FXML
    private Button tryLoginButton;

    @FXML
    private TextField loginField;

    @FXML
    private TextField passwordField;

    @FXML
    private Label incorrectDataLabel;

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
                this.userList = new UserList();
                break;
            } catch (SQLException e) {
                TextInputDialog dialog = new TextInputDialog();
                dialog.setTitle("DataBase with User List not Found!");
                dialog.setHeaderText("Enter file name");
                dialog.setContentText("File name: ");

                Optional<String> result = dialog.showAndWait();
            }
        }
        setupTooltips();
        setupAccessibleText();
        Platform.runLater(this::setupKeyboardShortcuts);
    }

    /**
     * Sets up tooltips for UI elements to provide user guidance.
     */
    private void setupTooltips() {
        tryLoginButton.setTooltip(new Tooltip("Click to attempt login"));
        loginField.setTooltip(new Tooltip("Enter your username here"));
        passwordField.setTooltip(new Tooltip("Enter your password here"));
        incorrectDataLabel.setVisible(false);
    }

    /**
     * Sets accessible text for UI elements to enhance accessibility for users.
     */
    private void setupAccessibleText() {
        tryLoginButton.setAccessibleText("Login button to attempt user login");
        loginField.setAccessibleText("Input field for username");
        passwordField.setAccessibleText("Input field for password");
        incorrectDataLabel.setAccessibleText("Label indicating incorrect login data");
    }

    /**
     * Sets up keyboard shortcuts for interacting with the login panel.
     * Provides shortcuts for logging in and focusing on input fields.
     */
    private void setupKeyboardShortcuts() {
        KeyCombination loginShortcut = new KeyCodeCombination(KeyCode.ENTER, KeyCombination.CONTROL_DOWN);
        tryLoginButton.getScene().getAccelerators().put(loginShortcut, () -> tryLoginButton.fire());

        KeyCombination focusLoginFieldShortcut = new KeyCodeCombination(KeyCode.U, KeyCombination.CONTROL_DOWN);
        loginField.getScene().getAccelerators().put(focusLoginFieldShortcut, () -> loginField.requestFocus());

        KeyCombination focusPasswordFieldShortcut = new KeyCodeCombination(KeyCode.P, KeyCombination.CONTROL_DOWN);
        passwordField.getScene().getAccelerators().put(focusPasswordFieldShortcut, () -> passwordField.requestFocus());
    }

    /**
     * Handles the login action when the login button is pressed.
     * Validates the username and password against the user list.
     * If successful, transitions to the hotel list view; otherwise, shows an error label.
     * 
     * @param event the action event triggered by the login button
     */
    @FXML
    private void handleLogin(ActionEvent event) {
        String username = loginField.getText();
        String password = passwordField.getText();

        Optional<User> optionalUser = userList.findUserByUsername(username);

        if (optionalUser.isPresent() && optionalUser.get().password().equals(password)) {
            switchToHotelListView(username);
        } else {
            incorrectDataLabel.setText("Invalid username or password.");
            incorrectDataLabel.setVisible(true);
        }
    }

    /**
     * Switches the view to the hotel list after successful login.
     * Loads the hotel list view and updates the current user in the controller.
     * 
     * @param givenUsername the username of the logged-in user
     */
    private void switchToHotelListView(String givenUsername) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pl/polsl/lab/ms306698/reservatioapp/HotelListView.fxml"));
            Parent newRoot = loader.load();

            HotelListViewController hotelListViewController = loader.getController();
            if (hotelListViewController != null) {
                hotelListViewController.setCurrentUser(userList.findUserByUsername(givenUsername).orElse(null));
                hotelListViewController.refreshLabels();
            } else {
                System.out.println("Controller not found.");
                return;
            }

            Stage currentStage = (Stage) tryLoginButton.getScene().getWindow();
            currentStage.setScene(new Scene(newRoot));
            currentStage.setTitle("Hotel List");

            currentStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to load the Hotel List view: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}
