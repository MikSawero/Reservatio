package pl.polsl.lab.ms306698.reservatio.view;

import java.util.Scanner;
import pl.polsl.lab.ms306698.reservatio.exceptions.IndexOutOfRangeException;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;

/**
 * Represents the view component in the MVC pattern for the Reservatio application.
 * Responsible for displaying information to the user and retrieving user input.
 * Provides methods to display hotel information, view all hotels, show messages,
 * and interact with the user through the console.
 * <p>
 * This class facilitates the interaction with the user by managing the console
 * input and output, providing feedback messages and displaying hotel information.
 * </p>
 * 
 * @author ms306698
 * @version 1.0
 */
public class ReservatioView {
    
    /**
     * Displays detailed information about a specific hotel.
     * 
     * @param hotel the {@link ReservatioModel} object containing the hotel's information
     */
    public void ViewHotelInfo(ReservatioModel hotel) {
        System.out.println();
        System.out.println("Hotel ID: " + hotel.getIndex());
        System.out.println("Hotel Name: " + hotel.getHotelName());
        System.out.println("Street: " + hotel.getStreet() + " " 
                + hotel.getHomeNumber() + "/" + hotel.getApartmentNumber());
        System.out.println("Town: " + hotel.getTown());
        System.out.println("Postal Code: " + hotel.getPostalCode());
        System.out.println("Country: " + hotel.getCountry());
        System.out.println();
    }
    
    /**
     * Displays information about all hotels in the provided hotel list.
     * Iterates over the hotel list and calls {@link #ViewHotelInfo} for each hotel.
     * 
     * @param hotelList the list of hotels to be displayed
     */
    public void viewAllHotels(ReservatioModelList hotelList) {
        for (int i = 0; i < hotelList.getTotalHotels(); i++) {
            try {
                this.ViewHotelInfo(hotelList.getHotel(i));
            } catch (IndexOutOfRangeException e) {
                System.out.println("Something went wrong...");
            }
        }
    }
    
    /**
     * Displays a specified message to the user.
     * 
     * @param message the message to be displayed
     */
    public void displayUserMessage(String message) {
        System.out.print(message);
    }
    
    /**
     * Displays the menu options for user input.
     * Provides the available options for navigating the application.
     */
    public void displayInputOptionsMessage() {
        this.displayUserMessage("Choose your option:\n");
        this.displayUserMessage("1. Search for a certain hotel\n");
        this.displayUserMessage("2. View all hotels\n");
        this.displayUserMessage("3. Exit program\n");
    }
    
    /**
     * Retrieves user input from the console as an integer.
     * Reads a line from the user and parses it to an integer.
     * 
     * @return the user's input as an integer
     * @throws NumberFormatException if the input is not a valid integer
     */
    public int getUserIntInput() {
        Scanner user_choice = new Scanner(System.in);
        return Integer.parseInt(user_choice.nextLine());
    }
    
    /**
     * Retrieves user input from the console as a string.
     * Reads a line from the user and returns it as a string.
     * 
     * @return the user's input as a string
     */
    public String getUserStringInput() {
        Scanner userStringInput = new Scanner(System.in);
        return userStringInput.nextLine();
    }
    
    /**
     * Clears the console screen by printing multiple newlines.
     * This helps to create the effect of a cleared screen for the user.
     */
    public void clearUserScreen() {
        System.out.print("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n"
                + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }
}
