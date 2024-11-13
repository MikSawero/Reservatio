package pl.polsl.lab.ms306698.reservatioapp.view;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;
import pl.polsl.lab.ms306698.reservatioapp.controller.ReservatioController;
import pl.polsl.lab.ms306698.reservatioapp.exceptions.FileNotFoundException;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatioapp.model.User;

/**
 * Controller for the hotel list view in the Reservatio application.
 * <p>
 * This class manages the display and interaction of the hotel list,
 * including search functionality, user login/logout options, and
 * tooltips for accessibility.
 * </p>
 */
public class HotelListViewController implements Initializable {

    @FXML
    private ListView<ReservatioModel> listView; // List view to display hotels

    @FXML
    private Button search; // Button to initiate a hotel search
    
    @FXML
    private TextField searchInput; // Text field for entering search keywords
    
    @FXML
    private Button loginOption; // Button for login/logout options
    
    @FXML
    private Label username; // Label to display the currently logged-in user's name
    
    private ObservableList<ReservatioModel> hotelObservableList; // List to hold hotel data
    
    private ReservatioController controller; // Controller for hotel reservations
    
    private User currentUser; // Current logged-in user

    /**
     * Constructs a new HotelListViewController.
     * <p>
     * Initializes the observable list for hotels and attempts to load hotel data
     * from a specified file, prompting the user for a new file name if the original
     * file is not found.
     * </p>
     */
    public HotelListViewController() {
        hotelObservableList = FXCollections.observableArrayList();
        
        String givenFileName = "HotelData.txt"; // Default hotel data file name
        
        boolean wrongFileName = true; // Flag to check for file errors
        while (wrongFileName) {
            try {
                this.controller = new ReservatioController(givenFileName);
                wrongFileName = false; // File successfully loaded
            } catch (FileNotFoundException e) {
                TextInputDialog dialog = new TextInputDialog();
                dialog.setTitle("File with Hotel List not Found!");
                dialog.setHeaderText("Enter filename with .txt extension");
                dialog.setContentText("File name: ");
                
                Optional<String> result = dialog.showAndWait();
                if (result.isPresent()) {
                    givenFileName = result.get(); // Update file name based on user input
                }
            }
        }
        
        // Populate hotel observable list from the loaded hotel data
        for (ReservatioModel x: controller.getModelList().getHotelList()) {
            hotelObservableList.add(x);
        }
    }

    /**
     * Initializes the hotel list view and sets up tooltips, accessible text,
     * keyboard shortcuts, and refreshes user information.
     *
     * @param url the location used to resolve relative paths for the root object,
     *            or null if the location is not known
     * @param rb  the resources used to localize the root object, or null if
     *            the root object was not localized
     */
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listView.setItems(hotelObservableList); // Bind hotel data to the list view
        listView.setEditable(true);
        listView.setCellFactory(hotelListView -> new HotelCellController()); // Set cell factory for the list view
        
        setupTooltips(); // Setup tooltips for accessibility
        setupAccessibleText(); // Setup accessible text for UI elements
        Platform.runLater(this::setupKeyboardShortcuts); // Setup keyboard shortcuts after UI is ready
        refreshLabels(); // Refresh displayed user information
    }
    
    /**
     * Sets up tooltips for the various UI components to enhance user experience.
     */
    private void setupTooltips() {
        Tooltip searchTooltip = new Tooltip("Click to search for hotels");
        search.setTooltip(searchTooltip);

        Tooltip searchInputTooltip = new Tooltip("Enter keywords to search for hotels");
        searchInput.setTooltip(searchInputTooltip);

        Tooltip loginTooltip = new Tooltip("Click to log in or log out");
        loginOption.setTooltip(loginTooltip);

        Tooltip usernameTooltip = new Tooltip("Displays the currently logged-in user");
        username.setTooltip(usernameTooltip); 
    }
    
    /**
     * Sets up accessible text descriptions for UI components to improve
     * accessibility for users with assistive technologies.
     */
    private void setupAccessibleText() {
        search.setAccessibleText("Search Button for hotels");
        searchInput.setAccessibleText("Input field for hotel search keywords");
        loginOption.setAccessibleText("Login or Logout Button");
        username.setAccessibleText("Displays the currently logged-in user");
    }
    
    /**
     * Sets up keyboard shortcuts for various actions within the hotel list view
     * to enhance user experience through quick access.
     */
    private void setupKeyboardShortcuts() {
        // Keyboard shortcut for the search button (Ctrl + S)
        KeyCombination searchShortcut = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN);
        search.getScene().getAccelerators().put(searchShortcut, () -> search.fire());

        // Keyboard shortcut for the login/logout button (Ctrl + L)
        KeyCombination loginShortcut = new KeyCodeCombination(KeyCode.L, KeyCombination.CONTROL_DOWN);
        loginOption.getScene().getAccelerators().put(loginShortcut, () -> loginOption.fire());

        // Keyboard shortcut for the search input field (Ctrl + F)
        KeyCombination searchInputShortcut = new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN);
        searchInput.getScene().getAccelerators().put(searchInputShortcut, () -> searchInput.requestFocus());
    }

    /**
     * Handles the login/logout option based on the current user state.
     * If the user is not logged in, it switches to the login panel.
     * If the user is logged in, it logs out the user and updates the UI.
     */
    @FXML
    public void logOption() {
        if (currentUser == null) {
            try {
                // Load the login panel
                Parent newRoot = FXMLLoader.load(getClass().getResource("/pl/polsl/lab/ms306698/reservatioapp/LoginPanel.fxml"));
                Stage currentStage = (Stage) loginOption.getScene().getWindow();
                Scene newScene = new Scene(newRoot);
                currentStage.setScene(newScene);
                currentStage.setTitle("Logowanie");
                currentStage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            currentUser = null; // Log out user
            username.setText("Guest"); // Reset username label
            loginOption.setText("Zaloguj się"); // Update button text
        }
    }
    
    /**
     * Sets the currently logged-in user.
     *
     * @param u the User object representing the logged-in user
     */
    public void setCurrentUser(User u) {
        this.currentUser = u;
    }

    /**
     * Refreshes the displayed labels to show the current user's login status.
     * If a user is logged in, their username is displayed; otherwise, "Guest" is shown.
     */
    public void refreshLabels() {
        if (currentUser != null) {
            username.setText(currentUser.userLogin());
            loginOption.setText("Wyloguj się"); // Update button text for logged-in state
        } else {
            username.setText("Guest"); // Default username
            loginOption.setText("Zaloguj się"); // Update button text for guest state
        }    
    }
}
