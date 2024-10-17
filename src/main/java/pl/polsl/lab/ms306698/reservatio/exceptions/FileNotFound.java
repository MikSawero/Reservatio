package pl.polsl.lab.ms306698.reservatio.exceptions;

/**
 *
 * @author ms306698
 */
public class FileNotFound extends Exception{
    public FileNotFound(){
        super("File not found!");
    }
    
    public FileNotFound(String message){
        super(message);
    }
    
    public FileNotFound(String message, Throwable cause){
        super(message, cause);
    }
}
