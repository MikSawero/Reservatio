package pl.polsl.lab.ms306698.reservatioapp;
        
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import pl.polsl.lab.ms306698.reservatioapp.exceptions.FileNotFoundException;
import pl.polsl.lab.ms306698.reservatioapp.exceptions.IndexOutOfRangeException;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModelList;

/**
 * Test class for the {@link ReservatioModelList} class.
 * This class contains unit tests for methods in the {@link ReservatioModelList} class,
 * including adding hotels, retrieving hotels by index, handling file loading errors,
 * and tracking the total number of hotels.
 * 
 * @author ms306698
 */
class ReservatioModelListTest {

    private ReservatioModelList reservatioModelList;
    private ReservatioModel Hotel;

    /**
     * Setup method executed before each test.
     * Initializes a {@link ReservatioModelList} with one mock hotel.
     */
    @BeforeEach
    void setUp() {
        Hotel = new ReservatioModel("Hotel Testowy", "Ulica Testowa", "1", "10", "Miasto", "Polska", "00-000");

        List<ReservatioModel> initialHotels = new ArrayList<>();
        initialHotels.add(Hotel);
        reservatioModelList = new ReservatioModelList((ArrayList<ReservatioModel>) initialHotels);
    }
    
    /**
     * Tests adding a new hotel to the hotel list.
     * Verifies that the hotel is added correctly to the list.
     */
    @Test
    void testAddToHotelList() {
        ReservatioModel newHotel = new ReservatioModel("Hotel Nowy", "Nowa Ulica", "2", "5", "Nowe Miasto", "Polska", "11-111");
        reservatioModelList.addToHotelList(newHotel);

        assertTrue(reservatioModelList.getHotelList().contains(newHotel));
    }
    
    /**
     * Parameterized test for retrieving a hotel by index.
     * Verifies that the hotel is correctly retrieved from the list or an exception is thrown
     * when the index is out of range.
     * 
     * @param index the index of the hotel to retrieve
     * @param expected the expected hotel name or exception
     * @throws IndexOutOfRangeException if the index is out of range
     */
    @ParameterizedTest
    @CsvSource({
        "0, Hotel Testowy",
        "-1, IndexOutOfRangeException",
        "2, IndexOutOfRangeException"
    })
    void testGetHotel(int index, String expected) throws IndexOutOfRangeException{
        if (expected.equals("IndexOutOfRangeException")) {
            assertThrows(IndexOutOfRangeException.class, () -> reservatioModelList.getHotel(index));
        } else {
            ReservatioModel hotel = reservatioModelList.getHotel(index);
            assertEquals(expected, hotel.hotelName());
        }
    }
    
    /**
     * Tests the scenario where the hotel list cannot be loaded due to a non-existent file.
     * Verifies that a {@link FileNotFoundException} is thrown when an invalid filename is provided.
     */
    @Test
    void testSetHotelList_FileNotFound() {
        String invalidFilename = "nonexistent_file.txt";

        Exception exception = assertThrows(FileNotFoundException.class, () ->
                reservatioModelList.setHotelList(invalidFilename));

        assertEquals("Something went wrong...", exception.getMessage());
    }

    /**
     * Tests the total number of hotels in the list.
     * Verifies that the hotel count is updated correctly when new hotels are added.
     */
    @Test
    void testTotalHotelsCount() {
        assertEquals(1, reservatioModelList.totalHotels); // Sprawdzamy początkową wartość
        ReservatioModel newHotel = new ReservatioModel("Hotel Extra", "Extra Ulica", "3", "7", "Extra Miasto", "Polska", "22-222");
        reservatioModelList.addToHotelList(newHotel);
        assertEquals(2, reservatioModelList.totalHotels); // Sprawdzamy po dodaniu
    }

}
