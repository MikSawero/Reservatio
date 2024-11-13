package pl.polsl.lab.ms306698.reservatioapp.exceptions;

/**
 * Exception thrown when a specified file cannot be found.
 * This custom exception is used to signal issues related to missing files
 * within the application, such as when trying to read data from a non-existent file.
 * It extends the standard {@link Exception} class.
 * <p>
 * This exception can be created with a default message, a custom message,
 * or a custom message along with a cause.
 * </p>
 * 
 * @author ms306698
 * @version 1.0
 */
public class FileNotFoundException extends Exception {

    /**
     * Constructs a new exception with the default message "File not found".
     */
    public FileNotFoundException() {
        super("File not found");
    }

    /**
     * Constructs a new exception with a specified detail message.
     * 
     * @param message the detail message to be provided for this exception
     */
    public FileNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception with a specified detail message and cause.
     * 
     * @param message the detail message to be provided for this exception
     * @param cause the cause of the exception, which can be used for debugging
     */
    public FileNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
