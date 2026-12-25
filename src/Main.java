import exception.BookNotFoundException;
import exception.BookUnavailableException;
import exception.MemberNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import model.Book;
import model.IssuedRecord;
import model.Member;
import service.FineCalculator;
import service.Library;
import util.InputValidator;

/**
 * Entry point and menu-driven console UI for the Library Management System.
 */
public class Main {

    private static final String LINE_SEPARATOR =
            "----------------------------------------------------------------------------------------------------";

    private final Library library;
    private final Scanner scanner;

    /**
     * Initializes the application controller with a {@link Library} instance and console {@link Scanner}.
     */
    public Main() {
        this.library = new Library("data");
        this.scanner = new Scanner(System.in);
    }

    /**
     * Application main method.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Main app = new Main();
        app.start();
    }

    private void start() {
        try {
            library.loadData();
            System.out.printf(
                    "Loaded %d book(s), %d member(s), and %d active issue record(s).%n",
                    library.getAllBooks().size(),
                    library.getAllMembers().size(),
                    library.getIssuedRecords().size()
            );
        } catch (IOException e) {
            System.err.println("Failed to initialize data files: " + e.getMessage());
            return;
        }

        runMenuLoop();

        try {
            library.saveData();
            System.out.println("All records saved. Exiting Library Management System. Goodbye!");
        } catch (IOException e) {
            System.err.println("Warning: Failed to save records on exit: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private void runMenuLoop() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice;
            try {
                choice = InputValidator.readMenuChoice(scanner, "Enter your choice (0-9): ", 0, 9);
            } catch (NoSuchElementException e) {
                System.out.println("\nInput stream closed. Saving and exiting...");
                break;
            }

            try {
                switch (choice) {
                    case 1:
                        handleAddBook();
                        break;
                    case 2:
                        handleDisplayAvailableBooks();
                        break;
                    case 3:
                        handleSearchBook();
                        break;
                    case 4:
                        handleRegisterMember();
                        break;
                    case 5:
                        handleDisplayMembers();
                        break;
                    case 6:
                        handleIssueBook();
                        break;
                    case 7:
                        handleReturnBook();
                        break;
                    case 8:
                        handleDisplayIssuedBooks();
                        break;
                    case 9:
                        handleCalculateFine();
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            } catch (NoSuchElementException e) {
                System.out.println("\nInput stream closed. Saving and exiting...");
                break;
            } catch (IllegalArgumentException | UncheckedIOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("====================================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM (OOPJ LAB)");
        System.out.println("====================================================");
        System.out.println("  1. Add New Book");
        System.out.println("  2. Display All Available Books");
        System.out.println("  3. Search Book (by Book ID or Title)");
        System.out.println("  4. Register Library Member");
        System.out.println("  5. Display All Registered Members");
        System.out.println("  6. Issue a Book to Member");
        System.out.println("  7. Return an Issued Book");
        System.out.println("  8. Display Currently Issued Books");
        System.out.println("  9. Calculate / Check Late Return Fine");
        System.out.println("  0. Save & Exit");
        System.out.println("====================================================");
    }

    private void handleAddBook() {
        System.out.println("\n--- Add New Book ---");
        String bookId = InputValidator.readNonEmptyString(scanner, "Enter Book ID (e.g., B016): ");
        String title = InputValidator.readNonEmptyString(scanner, "Enter Title: ");
        String author = InputValidator.readNonEmptyString(scanner, "Enter Author: ");
        String publisher = InputValidator.readNonEmptyString(scanner, "Enter Publisher: ");

        Book book = new Book(bookId, title, author, publisher);
        library.addBook(book);
        System.out.println("Book added successfully: " + book);
    }

    private void handleDisplayAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        List<Book> availableBooks = library.getAvailableBooks();
        if (availableBooks.isEmpty()) {
            System.out.println("No available books in the library right now.");
            return;
        }
        printBookTableHeader();
        for (Book book : availableBooks) {
            System.out.println(book.displayDetails());
        }
        System.out.println(LINE_SEPARATOR);
        System.out.println("Total available books: " + availableBooks.size());
    }

    private void handleSearchBook() {
        System.out.println("\n--- Search Book ---");
        System.out.println("  1. Search by Book ID");
        System.out.println("  2. Search by Title");
        int mode = InputValidator.readMenuChoice(scanner, "Choose search option (1-2): ", 1, 2);

        if (mode == 1) {
            String bookId = InputValidator.readNonEmptyString(scanner, "Enter Book ID: ");
            try {
                Book book = library.searchBook(bookId);
                printBookTableHeader();
                System.out.println(book.displayDetails());
                System.out.println(LINE_SEPARATOR);
            } catch (BookNotFoundException e) {
                System.out.println(e.getMessage());
            }
        } else {
            String query = InputValidator.readNonEmptyString(scanner, "Enter Title or keyword: ");
            List<Book> matches = library.searchBook(query, true);
            if (matches.isEmpty()) {
                System.out.println("No books matching title '" + query + "'.");
                return;
            }
            printBookTableHeader();
            for (Book book : matches) {
                System.out.println(book.displayDetails());
            }
            System.out.println(LINE_SEPARATOR);
            System.out.println("Matching book(s) found: " + matches.size());
        }
    }

    private void handleRegisterMember() {
        System.out.println("\n--- Register Library Member ---");
        String memberId = InputValidator.readNonEmptyString(scanner, "Enter Member ID (e.g., M006): ");
        String name = InputValidator.readNonEmptyString(scanner, "Enter Member Name: ");
        String contact = InputValidator.readNonEmptyString(scanner, "Enter Contact Details (Phone/Email): ");

        Member member = new Member(memberId, name, contact);
        library.registerMember(member);
        System.out.println("Member registered successfully: " + member);
    }

    private void handleDisplayMembers() {
        System.out.println("\n--- Registered Members ---");
        List<Member> members = library.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        System.out.println("------------------------------------------------------------------------");
        System.out.printf("%-10s | %-25s | %-30s%n", "Member ID", "Name", "Contact Details");
        System.out.println("------------------------------------------------------------------------");
        for (Member member : members) {
            System.out.println(member.displayDetails());
        }
        System.out.println("------------------------------------------------------------------------");
        System.out.println("Total registered members: " + members.size());
    }

    private void handleIssueBook() {
        System.out.println("\n--- Issue Book ---");
        String bookId = InputValidator.readNonEmptyString(scanner, "Enter Book ID to issue: ");
        String memberId = InputValidator.readNonEmptyString(scanner, "Enter Member ID: ");

        try {
            IssuedRecord record = library.issueBook(bookId, memberId);
            Book book = library.searchBook(record.getBookId());
            Member member = library.findMemberById(record.getMemberId());
            System.out.printf(
                    "Book '%s' (%s) issued to '%s' (%s).%nIssue Date: %s | Due Date: %s (Loan Period: %d days)%n",
                    book.getId(), book.getTitle(),
                    member.getMemberId(), member.getName(),
                    record.getIssueDate(), record.getDueDate(), FineCalculator.DEFAULT_LOAN_DAYS
            );
        } catch (BookNotFoundException | BookUnavailableException | MemberNotFoundException e) {
            System.out.println("Cannot issue book: " + e.getMessage());
        }
    }

    private void handleReturnBook() {
        System.out.println("\n--- Return Issued Book ---");
        String bookId = InputValidator.readNonEmptyString(scanner, "Enter Book ID to return: ");
        LocalDate returnDate = InputValidator.readDateOrDefault(
                scanner,
                "Enter Return Date (YYYY-MM-DD, press Enter for today " + LocalDate.now() + "): ",
                LocalDate.now()
        );

        try {
            IssuedRecord record = library.getActiveIssueRecord(bookId);
            long overdueDays = record.getOverdueDays(returnDate);
            double fine = library.returnBook(bookId, returnDate);
            System.out.printf("Book '%s' returned successfully on %s.%n", record.getBookId(), returnDate);
            if (overdueDays > 0) {
                System.out.printf(
                        "Overdue Days: %d (Due: %s) | Applicable Late Fine: Rs. %.2f%n",
                        overdueDays, record.getDueDate(), fine
                );
            } else {
                System.out.println("Returned on time. Late Fine: Rs. 0.00");
            }
        } catch (BookNotFoundException | BookUnavailableException e) {
            System.out.println("Cannot return book: " + e.getMessage());
        }
    }

    private void handleDisplayIssuedBooks() {
        System.out.println("\n--- Currently Issued Books ---");
        List<IssuedRecord> records = library.getIssuedRecords();
        if (records.isEmpty()) {
            System.out.println("No books are currently issued.");
            return;
        }
        LocalDate today = LocalDate.now();
        System.out.println("----------------------------------------------------------------------------------------------------------------");
        System.out.printf(
                "%-8s | %-28s | %-9s | %-20s | %-12s | %-12s | %-10s%n",
                "Book ID", "Title", "Member ID", "Member Name", "Issue Date", "Due Date", "Fine Today"
        );
        System.out.println("----------------------------------------------------------------------------------------------------------------");
        for (IssuedRecord record : records) {
            String title = resolveBookTitle(record.getBookId());
            String memberName = resolveMemberName(record.getMemberId());
            double fineToday = library.calculateFine(record.getDueDate(), today);
            System.out.printf(
                    "%-8s | %-28s | %-9s | %-20s | %-12s | %-12s | Rs. %.2f%n",
                    record.getBookId(),
                    truncate(title, 28),
                    record.getMemberId(),
                    truncate(memberName, 20),
                    record.getIssueDate(),
                    record.getDueDate(),
                    fineToday
            );
        }
        System.out.println("----------------------------------------------------------------------------------------------------------------");
        System.out.println("Total currently issued books: " + records.size());
    }

    private void handleCalculateFine() {
        System.out.println("\n--- Calculate / Check Late Return Fine ---");
        String bookId = InputValidator.readNonEmptyString(scanner, "Enter Issued Book ID: ");
        LocalDate asOfDate = InputValidator.readDateOrDefault(
                scanner,
                "Enter Evaluation Date (YYYY-MM-DD, press Enter for today " + LocalDate.now() + "): ",
                LocalDate.now()
        );

        try {
            IssuedRecord record = library.getActiveIssueRecord(bookId);
            long overdueDays = record.getOverdueDays(asOfDate);
            double fine = library.checkFineForBook(bookId, asOfDate);
            System.out.printf("Book ID     : %s (%s)%n", record.getBookId(), resolveBookTitle(record.getBookId()));
            System.out.printf("Member ID   : %s (%s)%n", record.getMemberId(), resolveMemberName(record.getMemberId()));
            System.out.printf("Issue Date  : %s%n", record.getIssueDate());
            System.out.printf("Due Date    : %s%n", record.getDueDate());
            System.out.printf("As-Of Date  : %s%n", asOfDate);
            System.out.printf("Overdue Days: %d%n", overdueDays);
            System.out.printf("Late Fine   : Rs. %.2f (Rate: Rs. %.2f/day after %d days)%n",
                    fine, FineCalculator.DAILY_FINE_RATE, FineCalculator.DEFAULT_LOAN_DAYS);
        } catch (BookNotFoundException | BookUnavailableException e) {
            System.out.println("Cannot check fine: " + e.getMessage());
        }
    }

    private void printBookTableHeader() {
        System.out.println(LINE_SEPARATOR);
        System.out.printf("%-8s | %-32s | %-24s | %-20s | %-10s%n",
                "Book ID", "Title", "Author", "Publisher", "Status");
        System.out.println(LINE_SEPARATOR);
    }

    private String resolveBookTitle(String bookId) {
        try {
            return library.searchBook(bookId).getTitle();
        } catch (BookNotFoundException e) {
            return "Unknown";
        }
    }

    private String resolveMemberName(String memberId) {
        try {
            return library.findMemberById(memberId).getName();
        } catch (MemberNotFoundException e) {
            return "Unknown";
        }
    }

    private static String truncate(String text, int maxLen) {
        if (text.length() <= maxLen) {
            return text;
        }
        return text.substring(0, maxLen - 3) + "...";
    }
}
