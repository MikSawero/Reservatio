
package pl.polsl.lab.ms306698.reservatio.exceptions;

/**
 *
 * @author sawic
 */
public class IndexOutOfRangeException extends Exception{
    public IndexOutOfRangeException(){
        super("Index out of range");
    }
    
    public IndexOutOfRangeException(String message){
        super(message);
    }
    
    public IndexOutOfRangeException(String message, Throwable cause){
        super(message, cause);
    }
}
