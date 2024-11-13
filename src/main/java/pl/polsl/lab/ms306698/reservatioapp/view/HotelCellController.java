package pl.polsl.lab.ms306698.reservatioapp.view;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModel;

/**
 * Controller for displaying a single hotel item in a ListView.
 * <p>
 * This class extends {@link ListCell} and is responsible for
 * populating the hotel details in the custom cell defined in 
 * the associated FXML file.
 * </p>
 */
public class HotelCellController extends ListCell<ReservatioModel> {

    @FXML
    private ImageView image; // Image view for displaying the hotel image
    
    @FXML
    private Label hotelName; // Label for the hotel's name
    
    @FXML
    private Label street; // Label for the hotel's street address
    
    @FXML
    private Label number; // Label for the hotel's building and apartment number
    
    @FXML
    private Label city; // Label for the hotel's city
    
    @FXML
    private Label country; // Label for the hotel's country
    
    @FXML
    private GridPane gridPane; // Layout container for the hotel details

    private FXMLLoader mLLoader; // Loader for the FXML file

    /**
     * Updates the display of the list cell with hotel information.
     * <p>
     * This method is called to update the contents of the cell based
     * on the given hotel model. If the cell is empty or no hotel is
     * provided, the cell will display nothing. Otherwise, it will
     * load the hotel data into the cell's UI components.
     * </p>
     *
     * @param hotel the hotel model containing information to display
     * @param empty indicates if the cell is empty
     */
    @Override
    protected void updateItem(ReservatioModel hotel, boolean empty) {
        super.updateItem(hotel, empty);

        if (empty || hotel == null) {
            setText(null);
            setGraphic(null);
        } else {
            // Load FXML only once to improve performance
            if (mLLoader == null) {
                mLLoader = new FXMLLoader(getClass().getResource("/pl/polsl/lab/ms306698/reservatioapp/HotelCell.fxml"));
                mLLoader.setController(this);
                try {
                    mLLoader.load(); // Load the FXML file
                } catch (IOException e) {
                    e.printStackTrace(); // Print error if loading fails
                    return; // Early return on load failure
                }
            }
            
            // Populate the cell with hotel data
            hotelName.setText(hotel.hotelName());
            street.setText(hotel.street());
            number.setText(hotel.apartmentNumber().isEmpty() ? hotel.homeNumber() : hotel.homeNumber() + "/" + hotel.apartmentNumber());
            city.setText(hotel.city());
            country.setText(hotel.country());
            
            setText(null); // No text for the list cell
            setGraphic(gridPane); // Set the graphic to the populated grid pane
        }
    }
}
