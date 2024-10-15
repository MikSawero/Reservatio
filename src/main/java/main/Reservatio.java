package main;

import Model.ReservatioModel;
import Model.ReservatioModelList;
import View.ReservatioView;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

import java.util.Vector;

/**
 *
 * @author miksawero
 */
public class Reservatio {

    public static void main(String[] args) {
        
        ReservatioView mainView = new ReservatioView();
                
        ReservatioModelList hotelList = new ReservatioModelList();
        
        mainView.ViewAllHotels(hotelList);
        
                                                      
    }
}
