package main;

import Model.ReservatioModel;
import Model.ReservatioModelList;
import View.ReservatioView;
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
        
        mainView.ViewHotelInfo(hotelTest);
        
        ReservatioModelList hotelList = new ReservatioModelList();
        
        hotelList.addToHotelList(hotelTest);
        hotelList.addToHotelList(hotelTest2);
        hotelList.addToHotelList(hotelTest3);
        hotelList.addToHotelList(hotelTest4);
        hotelList.addToHotelList(hotelTest5);
        mainView.ViewAllHotels(hotelList);
        
                                                      
    }
    
    private ArrayList<String[]> readFromInputStream(String filename) throws FileNotFoundException
    {
        ArrayList<String[]> hotel_data = new ArrayList<>();
        
        FileReader file_reader = new FileReader(filename);
        Scanner input = new Scanner(file_reader);
        /*("Aleja Gwiazd", 
            "Porzeczkowa",
           "25", "5",
           "Gliwice", "Polska",
           "48-100");*/
        while(input.hasNextLine())
        {
            String data = input.nextLine();
            String[] result = data.split("\\, ");
            String hotel_name = result[0];
            String street_name = result[1];
            String street_number = result[2];
            String apartment_number = result[3];
            String city = result[4];
            String country = result[5];
            String postal_code = result[6];
            
            hotel_data.add(result);
        }
        return hotel_data;
    };
}
