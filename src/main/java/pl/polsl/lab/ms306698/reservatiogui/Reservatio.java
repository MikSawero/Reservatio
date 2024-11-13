package pl.polsl.lab.ms306698.reservatio.main;

import pl.polsl.lab.ms306698.reservatio.controller.ReservatioController;
import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFoundException;
import pl.polsl.lab.ms306698.reservatio.view.ReservatioView;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;

/**
 * The main class of the Reservatio application.
 * This class initializes the application and starts the program by creating a controller.
 * The program expects a file name as a command-line argument, which contains hotel data.
 * <p>
 * The application follows the MVC (Model-View-Controller) pattern, where this class acts
 * as the entry point to start the controller with the specified data source.
 * </p>
 * 
 * @author ms306698
 * @version 1.0
 */
public class Reservatio {
    
    /**
     * The main method that serves as the entry point for the Reservatio application.
     * It accepts a command-line argument for the input file name containing hotel data.
     * The controller is then initialized with the specified file name to start the program.
     * 
     * @param args command-line arguments where the first argument is the input file name
     */
    public static void main(String args[]) {
        // Get the input file name from the command-line arguments
        String input_file_name = args[0];
        
        // Create a new ReservatioController with the specified input file
        ReservatioController controller = new ReservatioController(input_file_name);
    }
}
