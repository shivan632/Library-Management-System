package exception;

/**
 * Thrown when a book operation is invalid for the book's current availability state
 * (e.g., issuing an already issued book or returning an unissued book).
 */
public class BookUnavailableException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new {@code BookUnavailableException} with the specified detail message.
     *
     * @param message explanation of the availability conflict
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
