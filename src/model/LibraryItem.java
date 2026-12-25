package model;

/**
 * Abstract base class representing a general item in the library catalog.
 * Demonstrates abstraction and protected state shared with concrete subclasses.
 */
public abstract class LibraryItem {

    protected String id;
    protected String title;
    protected boolean available;

    /**
     * Constructs an available library item with the given ID and title.
     *
     * @param id    unique item identifier
     * @param title item title
     */
    public LibraryItem(String id, String title) {
        this(id, title, true);
    }

    /**
     * Constructs a library item with explicit availability.
     *
     * @param id        unique item identifier
     * @param title     item title
     * @param available initial availability status
     */
    public LibraryItem(String id, String title, boolean available) {
        setId(id);
        setTitle(title);
        this.available = available;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Item ID cannot be empty.");
        }
        this.id = id.trim();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Returns the type label of this catalog item (e.g., "Book").
     *
     * @return item type name
     */
    public abstract String getItemType();

    /**
     * Returns a formatted summary of this item's details for display.
     *
     * @return formatted details string
     */
    public abstract String displayDetails();
}
