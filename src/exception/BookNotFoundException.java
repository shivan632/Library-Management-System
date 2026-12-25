package exception;

/**
 * Thrown when a requested book cannot be located in the library catalog.
 */
public class BookNotFoundException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new {@code BookNotFoundException} with the specified detail message.
     *
     * @param message explanation of the missing book error
     */
    public BookNotFoundException(String message) {
        super(message);
    }
}
