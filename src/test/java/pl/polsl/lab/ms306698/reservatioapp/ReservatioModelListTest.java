/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.lab.ms306698.reservatioapp;

import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;


import pl.polsl.lab.ms306698.reservatioapp.exceptions.IndexOutOfRangeException;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModel;
import pl.polsl.lab.ms306698.reservatioapp.model.ReservatioModelList;

/**
 *
 * @author sawic
 */
public class ReservatioModelListTest {
    
    private ReservatioModelList reservatioModelList;
    
    @BeforeEach
    public void setUp(){
        ArrayList<ReservatioModel> testList = new ArrayList<ReservatioModel>();
        
        testList.add(new ReservatioModel("a", "b", "c", "d", "e", "f", "g"));
        testList.add(new ReservatioModel("1", "2", "3", "4", "5", "6", "7"));
        
        reservatioModelList = new ReservatioModelList(testList);
    }
    
    @ParameterizedTest
    @ValueSource(ints = {0, 1})
    public void testGetValidHotel(int candidate){
        try {
            assertTrue(null != reservatioModelList.getHotel(candidate).hotelName());
        } catch (IndexOutOfRangeException e) {
            fail("Get Hotel of index 0 fails");
        }
    }
    
    @Test
    public void testOfException(){
        
        IndexOutOfRangeException exception = assertThrows(
            IndexOutOfRangeException.class,
            () -> reservatioModelList.getHotel(5021),
            "Exception shoult be thrown");
        assertEquals("Index out of range",exception.getMessage()); 
    }
}
