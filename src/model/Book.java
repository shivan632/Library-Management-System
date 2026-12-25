package model;

/**
 * Concrete entity representing a Book in the library catalog.
 * Inherits common item fields and behavior from {@link LibraryItem}.
 */
public class Book extends LibraryItem {

    private String author;
    private String publisher;

    /**
     * Constructs a new available book.
     *
     * @param bookId    unique book identifier
     * @param title     book title
     * @param author    book author
     * @param publisher book publisher
     */
    public Book(String bookId, String title, String author, String publisher) {
        this(bookId, title, author, publisher, true);
    }

    /**
     * Constructs a book with an explicit availability flag.
     *
     * @param bookId    unique book identifier
     * @param title     book title
     * @param author    book author
     * @param publisher book publisher
     * @param available {@code true} if on shelf, {@code false} if issued
     */
    public Book(String bookId, String title, String author, String publisher, boolean available) {
        super(bookId, title, available);
        setAuthor(author);
        setPublisher(publisher);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        if (publisher == null || publisher.trim().isEmpty()) {
            throw new IllegalArgumentException("Publisher cannot be empty.");
        }
        this.publisher = publisher.trim();
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public String displayDetails() {
        return String.format(
                "%-8s | %-32s | %-24s | %-20s | %-10s",
                id,
                truncate(title, 32),
                truncate(author, 24),
                truncate(publisher, 20),
                available ? "Available" : "Issued"
        );
    }

    @Override
    public String toString() {
        return String.format(
                "%s [ID=%s, Title=%s, Author=%s, Publisher=%s, Available=%s]",
                getItemType(), id, title, author, publisher, available ? "Yes" : "No"
        );
    }

    private static String truncate(String text, int maxLen) {
        if (text.length() <= maxLen) {
            return text;
        }
        return text.substring(0, maxLen - 3) + "...";
    }
}
