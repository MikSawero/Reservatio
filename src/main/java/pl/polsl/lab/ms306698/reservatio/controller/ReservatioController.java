package pl.polsl.lab.ms306698.reservatio.controller;

import java.io.FileReader;
import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFoundException;
import pl.polsl.lab.ms306698.reservatio.exceptions.IndexOutOfRangeException;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;
import pl.polsl.lab.ms306698.reservatio.view.ReservatioView;

/**
 * Controller class responsible for handling user input and managing the interaction
 * between the model and the view in the Reservatio application.
 * It processes user input to perform operations like viewing hotels or searching by index.
 * <p>
 * This class connects the model and view, updating the view based on changes
 * in the model or user input.
 * </p>
 * 
 * @author ms306698
 * @version 1.0
 */
public class ReservatioController {
    
    /**
     * The model list that contains all the hotel data.
     */
    private ReservatioModelList modelList;
    
    /**
     * The view used to display messages and get input from the user.
     */
    private ReservatioView view;
    
    /**
     * Constructor that initializes the model and view, and starts processing user input.
     * 
     * @param filename the name of the file used to load the hotel data.
     */
    public ReservatioController(String filename) {
        this.view = new ReservatioView();   
        this.setModelList(filename);
        this.processUserInput();  
    }
    
    /**
     * Sets the model list by loading hotel data from the specified file.
     * Repeatedly prompts the user for a valid file name until the file is found.
     * 
     * @param filename the name of the file used to load the hotel data.
     */
    public void setModelList(String filename){
        while (true) {
            try {
                this.modelList = new ReservatioModelList(filename);
                break;
            } catch (FileNotFoundException e) {
                view.displayUserMessage("Couldn't find file. Try again: ");
                filename = view.getUserStringInput();
            }
        }
    }
    
    /**
     * Processes user input and directs the flow of the program based on the selected menu option.
     * It continues prompting the user for input until the exit option is selected.
     */
    public void processUserInput() {
        boolean exit = false;
        int userInput = 0;
        userInput = processUserMenuInput();
        
        while (!exit) {
            switch (userInput) {
                case 1:
                    view.clearUserScreen();
                    searchHotelByIndex();
                    userInput = 4;
                    break;
                case 2:
                    view.clearUserScreen();
                    view.viewAllHotels(modelList);
                    userInput = 4;
                    break;
                case 3:
                    exit = true;
                    view.displayUserMessage("Exiting the program. Goodbye!\n");
                    break;
                case 4:
                    view.displayUserMessage("What else would you like to do?\n");
                    view.displayInputOptionsMessage(); // Display menu options
                    userInput = view.getUserIntInput();
            }
        }
    }

    /**
     * Prompts the user to input a menu option and validates the input.
     * If the input is not a valid number or out of range, it will prompt the user to enter a valid option.
     * 
     * @return the validated user input for the menu option.
     */
    private int processUserMenuInput() {
        boolean incorrectInput = true;
        int userInput = 0;
        while (incorrectInput) {
            view.displayUserMessage("Welcome to Reservatio!\n");
            view.displayInputOptionsMessage(); // Display menu options
            try {
                userInput = view.getUserIntInput();
                checkIfInputIsValid(userInput, 1, 3);
                view.clearUserScreen();
                return userInput;
            } catch (NumberFormatException e) { 
                view.clearUserScreen();
                view.displayUserMessage("Please enter a number without characters. \n");
            } catch (IndexOutOfRangeException e) {
                view.clearUserScreen();
                view.displayUserMessage("Invalid choice. Please enter a valid option.\n");
            }
        }
        return userInput;
    }
    
    /**
     * Allows the user to search for a hotel by its index in the list.
     * Prompts the user until a valid index is entered, then displays the information for the selected hotel.
     */
    private void searchHotelByIndex() {
        while (true) {
            view.displayUserMessage("Choose hotel index from 1 to " + modelList.getTotalHotels() + "\n");
            try {
                int index = view.getUserIntInput() - 1; // Adjust for zero-based index
                // Check if the index is within the valid range
                checkIfInputIsValid(index, 0, modelList.getTotalHotels() - 1);
                ReservatioModel chosen_hotel = modelList.getHotel(index);
                view.ViewHotelInfo(chosen_hotel);
                break;
            } catch (IndexOutOfRangeException e) {
                view.displayUserMessage("Invalid choice. Please enter a valid option.\n");
            } catch (NumberFormatException e) { 
                view.clearUserScreen();
                view.displayUserMessage("Please enter a number without characters. \n");
            }
        }
    }
    
    /**
     * Checks if the given input value is within the specified range.
     * Throws an exception if the value is out of range.
     * 
     * @param givenValue the value to check.
     * @param minInput the minimum valid value.
     * @param maxInput the maximum valid value.
     * @return true if the input is within range.
     * @throws IndexOutOfRangeException if the input value is out of range.
     */
    private boolean checkIfInputIsValid(int givenValue, int minInput, int maxInput) throws IndexOutOfRangeException {
        if (givenValue < minInput || givenValue > maxInput) {
            throw new IndexOutOfRangeException("Index out of range. Please enter a valid index.");
        }
        return true;
    }
}
