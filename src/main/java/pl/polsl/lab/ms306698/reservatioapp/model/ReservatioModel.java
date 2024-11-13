package pl.polsl.lab.ms306698.reservatioapp.model;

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
 * 
 */
public record ReservatioModel(String hotelName, String street,
                            String homeNumber, String apartmentNumber,
                            String city, String country, String postalCode){};
