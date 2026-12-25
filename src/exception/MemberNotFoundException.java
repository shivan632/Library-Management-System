package exception;

/**
 * Thrown when a requested library member ID is not registered in the system.
 */
public class MemberNotFoundException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new {@code MemberNotFoundException} with the specified detail message.
     *
     * @param message explanation of the missing member error
     */
    public MemberNotFoundException(String message) {
        super(message);
    }
}
