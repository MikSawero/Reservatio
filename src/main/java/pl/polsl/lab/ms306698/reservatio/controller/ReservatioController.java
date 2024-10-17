/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.lab.ms306698.reservatio.controller;


import pl.polsl.lab.ms306698.reservatio.exceptions.FileNotFound;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatio.model.ReservatioModelList;
import pl.polsl.lab.ms306698.reservatio.view.ReservatioView;

/**
 *
 * @author sawic
 */
class ReservatioController {
        private ReservatioModel model;
        private ReservatioModelList model_list;
        private ReservatioView view;
        
        
        public ReservatioController(String filename){
            this.model = model;
            this.model_list = model_list;
            this.view = view;
        };
        
        public void processUserInput(int user_input){
            
            while(true)
            {
                switch(user_input){
                    case 1:
                        view.displayUserMessage("Choose hotel index from 1 to 5");
                        model_list.getHotel(view.getHotelIndex());
                      
                }
            }
        }
}
