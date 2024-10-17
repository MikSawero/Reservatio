package pl.polsl.lab.ms306698.reservatio.model;

import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFound;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;


/**
 *
 * @author SuperStudent-PL
 */
public class ReservatioModelList {
    public static ArrayList<ReservatioModel> hotelList = new ArrayList<>();

    public ReservatioModelList(String filename) throws FileNotFound{
        setHotelList(filename);
    }
    
    public void setHotelList(String filename)throws FileNotFound{
        Scanner scanner = new Scanner(System.in);
        FileReader file_reader = null;
        while(true){
            try {
                file_reader = new FileReader(filename);
                break;
            } catch (java.io.FileNotFoundException e) {
                System.out.println("Nie znaleziono podanego pliku: " + filename);
                System.out.println("Podaj poprawną nazwę pliku: ");
                filename = scanner.nextLine();
            }
            scanForHotels(file_reader);
        }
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
