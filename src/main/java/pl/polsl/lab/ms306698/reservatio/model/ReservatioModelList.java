package pl.polsl.lab.ms306698.reservatio.model;

import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;
import pl.polsl.lab.ms306698.reservatio.exceptions.IndexOutOfRangeException;


/**
 *
 * @author SuperStudent-PL
 */
public class ReservatioModelList {
    public static ArrayList<ReservatioModel> hotelList = new ArrayList<>();
    public int totalHotels = 0;

    public ReservatioModelList(String filename){
        setHotelList(filename);
    }
    
    public void setHotelList(String filename){
        Scanner scanner = new Scanner(System.in);
        FileReader file_reader = null;
        while(true){
            try {
                file_reader = new FileReader(filename);
                break;
            } catch (java.io.FileNotFoundException e) {
                System.out.println("Couldn`t find file. Try again: ");
                filename = scanner.nextLine();
            }
        }
        scanForHotels(file_reader);
    }
    
    public ReservatioModel getHotel(int index) throws IndexOutOfRangeException {
        return hotelList.get(index);
    }
    
    public void addToHotelList(ReservatioModel hotel){
        this.hotelList.add(hotel);
        totalHotels++;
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

    public ArrayList<ReservatioModel> getHotelList() {
         return hotelList;
    }
    
    public int getTotalHotels(){
        return totalHotels;
    }
};
