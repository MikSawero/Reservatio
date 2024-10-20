package pl.polsl.lab.ms306698.reservatio.model;

import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;
import pl.polsl.lab.ms306698.reservatio.exceptions.IndexOutOfRangeException;

/**
 * Represents a list of hotel models for the reservation system.
 * Provides methods to load hotel data from a file and manage the list of hotels.
 * Allows retrieval of individual hotels by index and adding new hotels to the list.
 * <p>
 * This class serves as the data model in the MVC (Model-View-Controller) pattern
 * for the Reservatio application, where hotel information is stored and managed.
 * </p>
 * 
 * @author ms306698
 * @version 1.0
 */
public class ReservatioModelList {
    
    /**
     * Static list to store all hotel models.
     */
    public static ArrayList<ReservatioModel> hotelList = new ArrayList<>();
    
    /**
     * The total number of hotels in the list.
     */
    public int totalHotels = 0;

    /**
     * Constructs a {@code ReservatioModelList} and loads hotel data from the specified file.
     * 
     * @param filename the name of the file containing hotel data
     * @throws FileNotFoundException if the specified file cannot be found
     */
    public ReservatioModelList(String filename) throws FileNotFoundException {
        setHotelList(filename);
    }
    
    /**
     * Sets the hotel list by reading data from the specified file.
     * If the file is not found, an exception is thrown.
     * 
     * @param filename the name of the file containing hotel data
     * @throws FileNotFoundException if the specified file cannot be found
     */
    public void setHotelList(String filename) throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);
        FileReader file_reader;
        try {
            file_reader = new FileReader(filename);
        } catch (java.io.FileNotFoundException e) {
            throw new FileNotFoundException("Something went wrong...");
        }

        scanForHotels(file_reader);
    }
    
    /**
     * Retrieves a hotel from the list based on the given index.
     * 
     * @param index the index of the hotel to retrieve
     * @return the {@code ReservatioModel} at the specified index
     * @throws IndexOutOfRangeException if the index is out of range
     */
    public ReservatioModel getHotel(int index) throws IndexOutOfRangeException {
        if (index < 0 || index >= hotelList.size()) {
            throw new IndexOutOfRangeException("Index out of range");
        }
        return hotelList.get(index);
    }
    
    /**
     * Adds a hotel to the list and increments the total number of hotels.
     * 
     * @param hotel the {@code ReservatioModel} to add to the list
     */
    public void addToHotelList(ReservatioModel hotel) {
        this.hotelList.add(hotel);
        totalHotels++;
    }
    
    /**
     * Scans the file for hotel data and adds each hotel to the list.
     * 
     * @param reader the {@code FileReader} used to read hotel data from the file
     */
    private void scanForHotels(FileReader reader) {
        Scanner input = new Scanner(reader);
        while (input.hasNextLine()) {
            scanHotel(input);
        }
    }
    
    /**
     * Parses a line of hotel data from the input and creates a new {@code ReservatioModel}.
     * Adds the parsed hotel to the list.
     * 
     * @param input the {@code Scanner} used to read hotel data
     */
    private void scanHotel(Scanner input) {
        String data = input.nextLine();
        String[] result = data.split("\\, ");
        String hotelName = result[0];
        String streetName = result[1];
        String streetNumber = result[2];
        String apartmentNumber = result[3];
        String city = result[4];
        String country = result[5];
        String postalCode = result[6];
            
        ReservatioModel hotel = new ReservatioModel(hotelName, streetName, streetNumber,
                    apartmentNumber, city, country, postalCode);
        this.addToHotelList(hotel);        
    }
    
    /**
     * Gets the list of hotels.
     * 
     * @return the list of {@code ReservatioModel} objects
     */
    public ArrayList<ReservatioModel> getHotelList() {
        return hotelList;
    }
    
    /**
     * Gets the total number of hotels in the list.
     * 
     * @return the total number of hotels
     */
    public int getTotalHotels() {
        return totalHotels;
    }
}
