package pl.polsl.lab.ms306698.reservatio.model;

/**
 *
 * @author miksawero
 */

public class ReservatioModel {
    
    public static int count;
    private String hotel_name;
    private String street;
    private String town;
    private String country;
    private String postal_code;
    private String home_number;
    private String apartment_number;
    public int index;
    
    public ReservatioModel(String hotel_name, String street,
                    String home_number,
                    String apartment_number,
                    String town,
                    String country,
                    String postal_code)
    {
        this.setHotelName(hotel_name);
        this.setStreet(street);
        this.setHomeNumber(home_number);
        this.setApartmentNumber(apartment_number);
        this.setTown(town);
        this.setCountry(country);
        this.setPostalCode(postal_code);
        ReservatioModel.count++;
        this.index = ReservatioModel.count;
    }
    public String getHotelName() {
        return hotel_name;
    }

    public void setHotelName(String hotel_name) {
        this.hotel_name = hotel_name;
    }

    public String getStreet() {
        return street;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPostalCode() {
        return postal_code;
    }

    public void setPostalCode(String postal_code) {
        this.postal_code = postal_code;
    }

    public String getHomeNumber() {
        return home_number;
    }

    public void setHomeNumber(String home_number) {
        this.home_number = home_number;
    }

    public String getApartmentNumber() {
        return apartment_number;
    }

    public void setApartmentNumber(String apartment_number) {
        this.apartment_number = apartment_number;
    }
    
}
