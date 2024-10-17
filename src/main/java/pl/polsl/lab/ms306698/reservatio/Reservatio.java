package pl.polsl.lab.ms306698.reservatio;


import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFound;
import pl.polsl.lab.ms306698.reservatio.view.ReservatioView;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;

/**
 *
 * @author miksawero
 */
public class Reservatio {

    public static void main(String[] args) throws FileNotFound {
        
        ReservatioView mainView = new ReservatioView();
                String first_argument = args[0];
        ReservatioModelList hotelList = new ReservatioModelList(first_argument);
        
        mainView.ViewHotelInfo(hotelList.getHotelList().get(1));
        
        System.out.println("Hello World");
        
                                                      
    }
}
