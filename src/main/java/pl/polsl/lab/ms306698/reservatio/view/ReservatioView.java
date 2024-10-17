package pl.polsl.lab.ms306698.reservatio.view;

import java.util.Scanner;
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
    
    public void ViewAllHotels(ReservatioModelList hotelList){
    }
    
    public void displayUserMessage(String message){
        System.out.print(message);
    }
    
    public int getHotelIndex()
    {
        Scanner hotel_index = new Scanner(System.in);
        
        return Integer.parseInt(hotel_index.nextLine());
    }
}
