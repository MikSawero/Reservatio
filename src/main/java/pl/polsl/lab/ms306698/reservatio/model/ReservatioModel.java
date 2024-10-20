package pl.polsl.lab.ms306698.reservatio.model;

/**
 * Represents a hotel reservation model containing details about a hotel.
 * This class includes hotel information such as the name, address, and
 * apartment details.
 * The {@code count} field keeps track of the total number of hotel instances.
 * Each instance has a unique index based on the creation order.
 * <p>
 * The class serves as a data representation for a hotel in the Reservatio application.
 * </p>
 * 
 * @author ms306698
 * @version 1.0
 */
public class ReservatioModel {
    
    /**
     * Static counter to keep track of the number of hotels created.
     */
    public static int count;
    
    /**
     * The name of the hotel.
     */
    private String hotelName;
    
    /**
     * The street where the hotel is located.
     */
    private String street;
    
    /**
     * The town where the hotel is located.
     */
    private String town;
    
    /**
     * The country where the hotel is located.
     */
    private String country;
    
    /**
     * The postal code for the hotel's location.
     */
    private String postalCode;
    
    /**
     * The home number for the hotel's address.
     */
    private String homeNumber;
    
    /**
     * The apartment number for the hotel's address, if applicable.
     */
    private String apartmentNumber;
    
    /**
     * The unique index of the hotel, assigned based on the order of creation.
     */
    public int index;
    
    /**
     * Constructs a new {@code ReservatioModel} with the specified details.
     * Increments the static {@code count} and assigns a unique index to this instance.
     * 
     * @param hotelName the name of the hotel
     * @param street the street where the hotel is located
     * @param homeNumber the home number of the hotel
     * @param apartmentNumber the apartment number of the hotel, if applicable
     * @param town the town where the hotel is located
     * @param country the country where the hotel is located
     * @param postalCode the postal code of the hotel's location
     */
    public ReservatioModel(String hotelName, String street,
                           String homeNumber, String apartmentNumber,
                           String town, String country, String postalCode) {
        this.setHotelName(hotelName);
        this.setStreet(street);
        this.setHomeNumber(homeNumber);
        this.setApartmentNumber(apartmentNumber);
        this.setTown(town);
        this.setCountry(country);
        this.setPostalCode(postalCode);
        ReservatioModel.count++;
        this.index = ReservatioModel.count;
    }
    
    /**
     * Gets the name of the hotel.
     * 
     * @return the hotel name
     */
    public String getHotelName() {
        return hotelName;
    }

    /**
     * Sets the name of the hotel.
     * 
     * @param hotelName the name to set for the hotel
     */
    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    /**
     * Gets the street where the hotel is located.
     * 
     * @return the hotel's street
     */
    public String getStreet() {
        return street;
    }

    /**
     * Sets the street for the hotel.
     * 
     * @param street the street to set for the hotel
     */
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Gets the town where the hotel is located.
     * 
     * @return the town of the hotel
     */
    public String getTown() {
        return town;
    }

    /**
     * Sets the town for the hotel.
     * 
     * @param town the town to set for the hotel
     */
    public void setTown(String town) {
        this.town = town;
    }

    /**
     * Gets the country where the hotel is located.
     * 
     * @return the country of the hotel
     */
    public String getCountry() {
        return country;
    }

    /**
     * Sets the country for the hotel.
     * 
     * @param country the country to set for the hotel
     */
    public void setCountry(String country) {
        this.country = country;
    }

    /**
     * Gets the postal code for the hotel's location.
     * 
     * @return the postal code of the hotel
     */
    public String getPostalCode() {
        return postalCode;
    }

    /**
     * Sets the postal code for the hotel.
     * 
     * @param postalCode the postal code to set for the hotel
     */
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    /**
     * Gets the home number for the hotel's address.
     * 
     * @return the home number of the hotel
     */
    public String getHomeNumber() {
        return homeNumber;
    }

    /**
     * Sets the home number for the hotel.
     * 
     * @param homeNumber the home number to set for the hotel
     */
    public void setHomeNumber(String homeNumber) {
        this.homeNumber = homeNumber;
    }

    /**
     * Gets the apartment number for the hotel's address.
     * 
     * @return the apartment number of the hotel
     */
    public String getApartmentNumber() {
        return apartmentNumber;
    }

    /**
     * Sets the apartment number for the hotel.
     * 
     * @param apartmentNumber the apartment number to set for the hotel
     */
    public void setApartmentNumber(String apartmentNumber) {
        this.apartmentNumber = apartmentNumber;
    }

    /**
     * Gets the unique index of the hotel.
     * 
     * @return the index of the hotel
     */
    public int getIndex() {
        return index;
    }

    /**
     * Sets the unique index for the hotel.
     * 
     * @param index the index to set for the hotel
     */
    public void setIndex(int index) {
        this.index = index;
    }
}
