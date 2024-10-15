package View;

import Model.ReservatioModel;
import Model.ReservatioModelList;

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
        for(int i = 0; i < hotelList.getHotelList().size(); i++){
           ViewHotelInfo(hotelList.getHotelList().get(i));
        }
    }
    
}
