package pl.polsl.lab.ms306698.reservatio.view;

import java.util.Scanner;
import pl.polsl.lab.ms306698.reservatio.exceptions.IndexOutOfRangeException;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;

/**
 *
 * @author miksawero
 */

public class ReservatioView {
    
    public void ViewHotelInfo(ReservatioModel hotel){
        System.out.println("Hotel ID: " + hotel.getIndex());
        System.out.println("Hotel Name: " + hotel.getHotelName());
        System.out.println("Street: " + hotel.getStreet() + " " 
                + hotel.getHomeNumber() + "/" + hotel.getApartmentNumber());
        System.out.println("Town: " + hotel.getTown());
        System.out.println("Postal Code: " + hotel.getPostalCode());
        System.out.println("Country: " + hotel.getCountry());
    }
    
    public void viewAllHotels(ReservatioModelList hotelList){
        for(int i = 0; i < hotelList.getTotalHotels(); i++){
            System.out.println();
            try{
                this.ViewHotelInfo(hotelList.getHotel(i));
            }
            catch(IndexOutOfRangeException e){
                System.out.println("Something went wrong...");
            }
            System.out.println();
        }
    }
    
    public void displayUserMessage(String message){
        System.out.print(message);
    }
    
    public void displayInputOptionsMessage(){
        this.displayUserMessage("Choose your option:\n");
        this.displayUserMessage("1.Search for certain Hotel\n");
        this.displayUserMessage("2.View all hotels\n");
        this.displayUserMessage("3.Exit program\n");
    }
    public int getUserInput()
    {
        Scanner user_choice = new Scanner(System.in);
        
        return Integer.parseInt(user_choice.nextLine());
    }
}
