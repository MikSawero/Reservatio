package pl.polsl.lab.ms306698.reservatio;


import pl.polsl.lab.ms306698.reservatio.view.ReservatioView;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

import java.util.Vector;

/**
 *
 * @author miksawero
 */
public class Reservatio {

    public static void main(String[] args) {
        
        ReservatioView mainView = new ReservatioView();
                
        ReservatioModelList hotelList = new ReservatioModelList();
        
        hotelList.setHotelList("HotelData.txt");
        
        mainView.ViewHotelInfo(hotelList.getHotelList().get(1));
        
        System.out.println("Hello World");
        
                                                      
    }
}
