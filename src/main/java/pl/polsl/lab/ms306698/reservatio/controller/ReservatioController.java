
package pl.polsl.lab.ms306698.reservatio.controller;


import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFound;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;
import pl.polsl.lab.ms306698.reservatio.view.ReservatioView;

/**
 *
 * @author sawic
 */
public class ReservatioController {
        private ReservatioModel model;
        private ReservatioModelList model_list;
        private ReservatioView view;
        
        
        public ReservatioController(String filename) throws FileNotFound{
            this.model = model;
            this.model_list = new ReservatioModelList(filename);
            this.view = new ReservatioView();
            this.processUserInput();
            
        };
        
        public void processUserInput(){
            boolean exit = false;
            int user_input = 10;
            view.displayUserMessage("Welcome to Reservatio!\n");
            while(!exit)
            {
                switch(user_input){
                    default:
                        
                        view.displayInputOptionsMessage();
                        user_input = view.getUserInput();
                        break;
                    case 1:
                        view.displayUserMessage("Choose hotel index from 1 to 5\n");
                        ReservatioModel chosen_hotel = model_list.getHotel(view.getUserInput() - 1);
                        view.ViewHotelInfo(chosen_hotel);
                        user_input = 215521;
                        break;
                    case 2:
                        view.ViewAllHotels(model_list);
                        user_input = 21521;
                        break;
                    case 3:
                        exit = true;
                }
                view.displayUserMessage("What else would you like to do?\n");
            }
        }
}
