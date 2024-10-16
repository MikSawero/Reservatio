package pl.polsl.lab.ms306698.reservatio.model;

/**
 *
 * @author miksawero
 */

public class ReservatioModel {
    
    public static int count;
    private String hotelName;
    private String street;
    private String town;
    private String country;
    private String postalCode;
    private String homeNumber;
    private String apartmentNumber;
    public int index;
    
    public ReservatioModel(String givenHotelName, String givenStreet,
                    String givenHomeNumber,
                    String givenApartmentNumber,
                    String givenTown,
                    String givenCountry,
                    String givenPostalCode)
    {
        this.setHotelName(givenHotelName);
        this.setStreet(givenStreet);
        this.setHomeNumber(givenHomeNumber);
        this.setApartmentNumber(givenApartmentNumber);
        this.setTown(givenTown);
        this.setCountry(givenCountry);
        this.setPostalCode(givenPostalCode);
        ReservatioModel.count++;
        this.index = ReservatioModel.count;
    }
    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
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
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getHomeNumber() {
        return homeNumber;
    }

    public void setHomeNumber(String homeNumber) {
        this.homeNumber = homeNumber;
    }

    public String getApartmentNumber() {
        return apartmentNumber;
    }

    public void setApartmentNumber(String apartmentNumber) {
        this.apartmentNumber = apartmentNumber;
    }
    
}
