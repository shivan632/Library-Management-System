package service;

import exception.BookNotFoundException;
import exception.BookUnavailableException;
import exception.MemberNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import model.Book;
import model.IssuedRecord;
import model.Member;
import util.FileManager;
import util.InputValidator;

/**
 * Core library management service coordinating books, members, circulation records,
 * overdue fine calculations, and persistent file storage.
 */
public class Library implements Borrowable, FineCalculator {

    private final List<Book> books;
    private final Map<String, Book> bookById;

    private final List<Member> members;
    private final Map<String, Member> memberById;

    private final List<IssuedRecord> issuedRecords;
    private final Map<String, IssuedRecord> issuedByBookId;

    private final FileManager fileManager;

    /**
     * Constructs a {@code Library} instance storing records in the default {@code data} directory.
     */
    public Library() {
        this("data");
    }

    /**
     * Constructs a {@code Library} instance bound to a custom data directory.
     *
     * @param dataDirectory path to persistence directory
     */
    public Library(String dataDirectory) {
        this.books = new ArrayList<>();
        this.bookById = new HashMap<>();
        this.members = new ArrayList<>();
        this.memberById = new HashMap<>();
        this.issuedRecords = new ArrayList<>();
        this.issuedByBookId = new HashMap<>();
        this.fileManager = new FileManager(dataDirectory);
    }

    /**
     * Loads books, members, and active issue records from disk and reconciles state consistency.
     *
     * @throws IOException if reading data files fails
     */
    public void loadData() throws IOException {
        books.clear();
        bookById.clear();
        members.clear();
        memberById.clear();
        issuedRecords.clear();
        issuedByBookId.clear();

        for (Book book : fileManager.loadBooks()) {
            String key = InputValidator.normalizeId(book.getId());
            if (!bookById.containsKey(key)) {
                books.add(book);
                bookById.put(key, book);
            }
        }

        for (Member member : fileManager.loadMembers()) {
            String key = InputValidator.normalizeId(member.getMemberId());
            if (!memberById.containsKey(key)) {
                members.add(member);
                memberById.put(key, member);
            }
        }

        List<IssuedRecord> rawIssued = fileManager.loadIssuedRecords();
        reconcileState(rawIssued);
    }

    /**
     * Persists all books, members, and active issue records to disk.
     *
     * @throws IOException if writing data files fails
     */
    public void saveData() throws IOException {
        fileManager.saveBooks(books);
        fileManager.saveMembers(members);
        fileManager.saveIssuedRecords(issuedRecords);
    }

    /**
     * Adds a new book to the catalog and persists the change.
     *
     * @param book book entity to add
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null.");
        }
        InputValidator.validateNoDelimiter(book.getId(), "Book ID");
        InputValidator.validateNoDelimiter(book.getTitle(), "Title");
        InputValidator.validateNoDelimiter(book.getAuthor(), "Author");
        InputValidator.validateNoDelimiter(book.getPublisher(), "Publisher");

        String key = InputValidator.normalizeId(book.getId());
        if (bookById.containsKey(key)) {
            throw new IllegalArgumentException("Book ID '" + book.getId() + "' already exists.");
        }

        books.add(book);
        bookById.put(key, book);
        persistChanges();
    }

    /**
     * Returns an unmodifiable view of all books in the catalog.
     *
     * @return all catalog books
     */
    public List<Book> getAllBooks() {
        return Collections.unmodifiableList(books);
    }

    /**
     * Returns all books currently available for borrowing.
     *
     * @return list of available books
     */
    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    /**
     * Searches for a single book by exact Book ID (case-insensitive).
     *
     * @param bookId identifier of the book
     * @return matching {@link Book}
     * @throws BookNotFoundException if no book exists with the given ID
     */
    public Book searchBook(String bookId) throws BookNotFoundException {
        String key = InputValidator.normalizeId(bookId);
        Book book = bookById.get(key);
        if (book == null) {
            throw new BookNotFoundException("Book with ID '" + bookId + "' not found.");
        }
        return book;
    }

    /**
     * Overloaded search supporting case-insensitive title or general keyword search.
     *
     * @param query   search text
     * @param byTitle {@code true} to match against book titles only; {@code false} to match title or author
     * @return list of matching books
     */
    public List<Book> searchBook(String query, boolean byTitle) {
        if (query == null || query.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String needle = query.trim().toLowerCase(Locale.ROOT);
        List<Book> matches = new ArrayList<>();
        for (Book book : books) {
            boolean matched = book.getTitle().toLowerCase(Locale.ROOT).contains(needle);
            if (!byTitle && !matched) {
                matched = book.getAuthor().toLowerCase(Locale.ROOT).contains(needle);
            }
            if (matched) {
                matches.add(book);
            }
        }
        return matches;
    }

    /**
     * Registers a new library member and persists the change.
     *
     * @param member member entity to register
     */
    public void registerMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        InputValidator.validateNoDelimiter(member.getMemberId(), "Member ID");
        InputValidator.validateNoDelimiter(member.getName(), "Member Name");
        InputValidator.validateNoDelimiter(member.getContactDetails(), "Contact Details");

        String key = InputValidator.normalizeId(member.getMemberId());
        if (memberById.containsKey(key)) {
            throw new IllegalArgumentException("Member ID '" + member.getMemberId() + "' is already registered.");
        }

        members.add(member);
        memberById.put(key, member);
        persistChanges();
    }

    /**
     * Returns an unmodifiable view of all registered members.
     *
     * @return list of registered members
     */
    public List<Member> getAllMembers() {
        return Collections.unmodifiableList(members);
    }

    /**
     * Finds a registered member by ID (case-insensitive).
     *
     * @param memberId member identifier
     * @return matching {@link Member}
     * @throws MemberNotFoundException if member ID is not registered
     */
    public Member findMemberById(String memberId) throws MemberNotFoundException {
        String key = InputValidator.normalizeId(memberId);
        Member member = memberById.get(key);
        if (member == null) {
            throw new MemberNotFoundException("Member with ID '" + memberId + "' is not registered.");
        }
        return member;
    }

    @Override
    public IssuedRecord issueBook(String bookId, String memberId)
            throws BookNotFoundException, BookUnavailableException, MemberNotFoundException {
        Book book = searchBook(bookId);
        Member member = findMemberById(memberId);

        String bookKey = InputValidator.normalizeId(book.getId());
        if (!book.isAvailable() || issuedByBookId.containsKey(bookKey)) {
            throw new BookUnavailableException(
                    "Book '" + book.getId() + "' (" + book.getTitle() + ") is currently unavailable."
            );
        }

        IssuedRecord record = new IssuedRecord(book.getId(), member.getMemberId(), LocalDate.now());
        book.setAvailable(false);
        issuedRecords.add(record);
        issuedByBookId.put(bookKey, record);
        persistChanges();
        return record;
    }

    @Override
    public double returnBook(String bookId)
            throws BookNotFoundException, BookUnavailableException {
        return returnBook(bookId, LocalDate.now());
    }

    @Override
    public double returnBook(String bookId, LocalDate returnDate)
            throws BookNotFoundException, BookUnavailableException {
        if (returnDate == null) {
            throw new IllegalArgumentException("Return date cannot be null.");
        }
        Book book = searchBook(bookId);
        String bookKey = InputValidator.normalizeId(book.getId());
        IssuedRecord record = issuedByBookId.get(bookKey);

        if (record == null || book.isAvailable()) {
            throw new BookUnavailableException(
                    "Book '" + book.getId() + "' (" + book.getTitle() + ") is not currently issued."
            );
        }
        if (returnDate.isBefore(record.getIssueDate())) {
            throw new IllegalArgumentException(
                    "Return date (" + returnDate + ") cannot be earlier than issue date (" + record.getIssueDate() + ")."
            );
        }

        double fine = calculateFine(record.getDueDate(), returnDate);
        book.setAvailable(true);
        issuedByBookId.remove(bookKey);
        issuedRecords.remove(record);
        persistChanges();
        return fine;
    }

    /**
     * Returns an unmodifiable list of currently active issue records.
     *
     * @return list of active {@link IssuedRecord} objects
     */
    public List<IssuedRecord> getIssuedRecords() {
        return Collections.unmodifiableList(issuedRecords);
    }

    /**
     * Retrieves the active issue record for a specific book.
     *
     * @param bookId target book ID
     * @return active {@link IssuedRecord}
     * @throws BookNotFoundException    if the book does not exist
     * @throws BookUnavailableException if the book is not currently issued
     */
    public IssuedRecord getActiveIssueRecord(String bookId)
            throws BookNotFoundException, BookUnavailableException {
        Book book = searchBook(bookId);
        IssuedRecord record = issuedByBookId.get(InputValidator.normalizeId(book.getId()));
        if (record == null) {
            throw new BookUnavailableException(
                    "Book '" + book.getId() + "' (" + book.getTitle() + ") is not currently issued."
            );
        }
        return record;
    }

    /**
     * Checks the applicable late return fine for a currently issued book as of {@code asOfDate}.
     *
     * @param bookId   target book ID
     * @param asOfDate evaluation date
     * @return applicable fine in Rs.
     * @throws BookNotFoundException    if the book does not exist
     * @throws BookUnavailableException if the book is not currently issued
     */
    public double checkFineForBook(String bookId, LocalDate asOfDate)
            throws BookNotFoundException, BookUnavailableException {
        if (asOfDate == null) {
            throw new IllegalArgumentException("Evaluation date cannot be null.");
        }
        IssuedRecord record = getActiveIssueRecord(bookId);
        return calculateFine(record.getDueDate(), asOfDate);
    }

    @Override
    public double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        if (dueDate == null || returnDate == null) {
            throw new IllegalArgumentException("Due date and return date cannot be null.");
        }
        long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return calculateFine(overdueDays);
    }

    @Override
    public double calculateFine(long overdueDays) {
        long clampedDays = Math.max(0L, overdueDays);
        return clampedDays * DAILY_FINE_RATE;
    }

    private void reconcileState(List<IssuedRecord> rawIssued) {
        for (IssuedRecord record : rawIssued) {
            String bookKey = InputValidator.normalizeId(record.getBookId());
            String memberKey = InputValidator.normalizeId(record.getMemberId());

            if (!bookById.containsKey(bookKey) || !memberById.containsKey(memberKey)) {
                System.err.printf(
                        "Warning: Discarding orphaned issue record (BookID=%s, MemberID=%s).%n",
                        record.getBookId(), record.getMemberId()
                );
                continue;
            }
            if (issuedByBookId.containsKey(bookKey)) {
                System.err.printf(
                        "Warning: Discarding duplicate issue record for BookID=%s.%n",
                        record.getBookId()
                );
                continue;
            }
            issuedRecords.add(record);
            issuedByBookId.put(bookKey, record);
        }

        // Keep every book's availability flag strictly synchronized with active issued records.
        for (Book book : books) {
            String key = InputValidator.normalizeId(book.getId());
            book.setAvailable(!issuedByBookId.containsKey(key));
        }
    }

    private void persistChanges() {
        try {
            saveData();
        } catch (IOException e) {
            throw new UncheckedIOException("Unable to persist library data to disk.", e);
        }
    }
}
