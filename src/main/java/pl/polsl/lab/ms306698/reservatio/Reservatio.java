package pl.polsl.lab.ms306698.reservatio;


import pl.polsl.lab.ms306698.reservatio.controller.ReservatioController;
import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFound;
import pl.polsl.lab.ms306698.reservatio.view.ReservatioView;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;

/**
 *
 * @author miksawero
 */
public class Reservatio {
    public static void main(String args[]) throws FileNotFound{
        String input_file_name = args[0];
        ReservatioController controller = new ReservatioController(input_file_name);
    }
}
