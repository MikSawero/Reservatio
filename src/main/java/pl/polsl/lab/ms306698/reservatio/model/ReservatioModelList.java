package pl.polsl.lab.ms306698.reservatio.model;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author SuperStudent-PL
 */
public class ReservatioModelList {
    public static ArrayList<ReservatioModel> hotelList = new ArrayList<>();

    public void setHotelList(String filename){
        FileReader file_reader = null;
        try {
            file_reader = new FileReader(filename);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ReservatioModelList.class.getName()).log(Level.SEVERE, null, ex);
        }
        scanForHotels(file_reader);
    }

    public ArrayList<ReservatioModel> getHotelList() {
        return this.hotelList;
    }
    
    public void addToHotelList(ReservatioModel hotel){
        this.hotelList.add(hotel);
    }
    
    private void scanForHotels(FileReader reader){
    Scanner input = new Scanner(reader);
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
            
            ReservatioModel a = new ReservatioModel(hotel_name, street_name, street_number,
                    apartment_number, city, country, postal_code);
            this.addToHotelList(a);
        }
    }
};
