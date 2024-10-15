package Model;

import java.util.ArrayList;

/**
 *
 * @author SuperStudent-PL
 */
public class ReservatioModelList {
    public static ArrayList<ReservatioModel> hotelList = new ArrayList<ReservatioModel>();

    public ArrayList<ReservatioModel> getHotelList() {
        return hotelList;
    }

    public void setHotelList(ArrayList<ReservatioModel> hotelList) {
        this.hotelList = hotelList;
    }
    
    public void addToHotelList(ReservatioModel hotel){
        this.hotelList.add(hotel);
    }
}
