package pl.polsl.lab.ms306698.reservatioapp.controller;

import pl.polsl.lab.ms306698.reservatioapp.exceptions.FileNotFoundException;
import pl.polsl.lab.ms306698.reservatioapp.exceptions.IndexOutOfRangeException;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModelList;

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
    
    /**
     * Constructor that initializes the model and view, and starts processing user input.
     * 
     * @param filename the name of the file used to load the hotel data.
     */
    public ReservatioController(String filename) throws FileNotFoundException {  
        this.setModelList(filename);
        //this.processUserInput();  
    }
    
    /**
     * Sets the model list by loading hotel data from the specified file.
     * Repeatedly prompts the user for a valid file name until the file is found.
     * 
     * @param filename the name of the file used to load the hotel data.
     */
    public void setModelList(String filename) throws FileNotFoundException{
        this.modelList = new ReservatioModelList(filename);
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
    
    public ReservatioModelList getModelList(){
        return this.modelList;
    }
}
