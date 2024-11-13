package pl.polsl.lab.ms306698.reservatioapp.exceptions;

/**
 * Exception thrown when an index is out of the expected range.
 * This custom exception is used to signal an invalid index access
 * within the application, such as when accessing a hotel list by index.
 * It extends the standard {@link Exception} class.
 * <p>
 * This exception can be created with a default message, a custom message,
 * or a custom message along with a cause.
 * </p>
 * 
 * @author ms306698
 * @version 1.0
 */
public class IndexOutOfRangeException extends Exception {

    /**
     * Constructs a new exception with the default message "Index out of range".
     */
    public IndexOutOfRangeException() {
        super("Index out of range");
    }

    /**
     * Constructs a new exception with a specified detail message.
     * 
     * @param message the detail message to be provided for this exception
     */
    public IndexOutOfRangeException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception with a specified detail message and cause.
     * 
     * @param message the detail message to be provided for this exception
     * @param cause the cause of the exception, which can be used for debugging
     */
    public IndexOutOfRangeException(String message, Throwable cause) {
        super(message, cause);
    }
}
