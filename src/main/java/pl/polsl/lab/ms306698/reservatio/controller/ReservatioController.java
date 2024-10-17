
package pl.polsl.lab.ms306698.reservatio.controller;


import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFoundException;
import pl.polsl.lab.ms306698.reservatio.exceptions.IndexOutOfRangeException;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;
import pl.polsl.lab.ms306698.reservatio.view.ReservatioView;

/**
 *
 * @author sawic
 */
public class ReservatioController {
    
    private ReservatioModelList model_list;
    private ReservatioView view;
        
        
    public ReservatioController(String filename){
        this.model_list = new ReservatioModelList(filename);
        this.view = new ReservatioView();
        this.processUserInput();        
    };
        
    public void processUserInput()
    {
        boolean exit = false;
        int user_input;
        view.displayUserMessage("Welcome to Reservatio!\n");
        view.displayInputOptionsMessage(); // Display menu options
        user_input = view.getUserInput();
        while (!exit) 
        {
            switch (user_input) 
            {
                case 1:
                    view.displayUserMessage("Choose hotel index from 1 to " + model_list.getTotalHotels() + "\n");
                    try {
                        int index = view.getUserInput() - 1; // Adjust for zero-based index
                        // Check if the index is within valid range
                        if (index < 0 || index >= model_list.getTotalHotels()) {
                            throw new IndexOutOfRangeException("Index out of range. Please enter a valid index.");
                        }
                        ReservatioModel chosen_hotel = model_list.getHotel(index);
                        view.ViewHotelInfo(chosen_hotel);
                        user_input = 4;
                    } catch (IndexOutOfRangeException e) {
                        view.displayUserMessage("Invalid choice. Please enter a valid option.\n");
                        break;
                    }
                    break;

                case 2:
                    view.viewAllHotels(model_list);
                    user_input = 4;
                    break;

                case 3:
                    exit = true;
                    view.displayUserMessage("Exiting the program. Goodbye!\n");
                    break;
                case 4:
                    view.displayUserMessage("What else would you like to do?\n");
                    view.displayInputOptionsMessage(); // Display menu options
                    user_input = view.getUserInput();
            }
        }
    }
}
