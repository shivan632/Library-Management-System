# Class Design

All classes reside under `src/` with clean package separation (`model`, `service`, `exception`, `util`, and root `Main`).

---

## 1. Architecture Overview

```text
Main (CLI UI)
 └── uses ──> Library (implements Borrowable, FineCalculator)
               ├── manages ──> Book (extends LibraryItem)
               ├── manages ──> Member
               ├── manages ──> IssuedRecord
               ├── uses    ──> FileManager (load/save)
               ├── uses    ──> InputValidator
               └── throws  ──> BookNotFoundException
                               BookUnavailableException
                               MemberNotFoundException
```

---

## 2. Package: `model`

### 2.1 `LibraryItem` (`public abstract class LibraryItem`)
Abstract base class representing any catalog item in the library.

- **Fields:**
  - `protected String id` — Unique item identifier (e.g., `B001`)
  - `protected String title` — Item title
  - `protected boolean available` — Availability flag (`true` if on shelf, `false` if issued)
- **Constructors:**
  - `public LibraryItem(String id, String title)` — Sets `available = true` via `this(id, title, true)`
  - `public LibraryItem(String id, String title, boolean available)`
- **Methods:**
  - `public String getId()` / `public void setId(String id)`
  - `public String getTitle()` / `public void setTitle(String title)`
  - `public boolean isAvailable()` / `public void setAvailable(boolean available)`
  - `public abstract String getItemType()`
  - `public abstract String displayDetails()`

### 2.2 `Book` (`public class Book extends LibraryItem`)
Concrete entity representing a physical book.

- **Fields:**
  - `private String author`
  - `private String publisher`
- **Constructors:**
  - `public Book(String bookId, String title, String author, String publisher)` — Calls `super(bookId, title, true)`
  - `public Book(String bookId, String title, String author, String publisher, boolean available)` — Calls `super(bookId, title, available)`
- **Methods:**
  - `public String getAuthor()` / `public void setAuthor(String author)`
  - `public String getPublisher()` / `public void setPublisher(String publisher)`
  - `@Override public String getItemType()` — Returns `"Book"`
  - `@Override public String displayDetails()` — Formatted multi-column / readable summary string
  - `@Override public String toString()` — Human-readable representation

### 2.3 `Member` (`public class Member`)
Represents a registered library member.

- **Fields:**
  - `private String memberId`
  - `private String name`
  - `private String contactDetails`
- **Constructors:**
  - `public Member(String memberId, String name)` — Calls `this(memberId, name, "N/A")`
  - `public Member(String memberId, String name, String contactDetails)`
- **Methods:**
  - `public String getMemberId()` / `public void setMemberId(String memberId)`
  - `public String getName()` / `public void setName(String name)`
  - `public String getContactDetails()` / `public void setContactDetails(String contactDetails)`
  - `public String displayDetails()`
  - `@Override public String toString()`

### 2.4 `IssuedRecord` (`public class IssuedRecord`)
Represents an active book-borrowing transaction.

- **Fields:**
  - `private String bookId`
  - `private String memberId`
  - `private LocalDate issueDate`
  - `private LocalDate dueDate`
- **Constructors:**
  - `public IssuedRecord(String bookId, String memberId, LocalDate issueDate, LocalDate dueDate)`
  - `public IssuedRecord(String bookId, String memberId, LocalDate issueDate)` — Automatically computes `dueDate = issueDate.plusDays(FineCalculator.DEFAULT_LOAN_DAYS)`
- **Methods:**
  - `public String getBookId()`
  - `public String getMemberId()`
  - `public LocalDate getIssueDate()`
  - `public LocalDate getDueDate()`
  - `public boolean isOverdue(LocalDate referenceDate)`
  - `@Override public String toString()`

---

## 3. Package: `service`

### 3.1 `Borrowable` (`public interface Borrowable`)
Defines the circulation contract for borrowing and returning items.

- **Methods:**
  - `IssuedRecord issueBook(String bookId, String memberId) throws BookNotFoundException, BookUnavailableException, MemberNotFoundException`
  - `double returnBook(String bookId) throws BookNotFoundException, BookUnavailableException`
  - `double returnBook(String bookId, LocalDate returnDate) throws BookNotFoundException, BookUnavailableException` *(overloaded for explicit/tested return date)*

### 3.2 `FineCalculator` (`public interface FineCalculator`)
Defines the overdue fine calculation policy.

- **Constants:**
  - `int DEFAULT_LOAN_DAYS = 14;`
  - `double DAILY_FINE_RATE = 10.0;`
- **Methods:**
  - `double calculateFine(LocalDate dueDate, LocalDate returnDate);`
  - `double calculateFine(long overdueDays);` *(overloaded)*

### 3.3 `Library` (`public class Library implements Borrowable, FineCalculator`)
Core service coordinating collections, operations, validation, and persistence.

- **Fields (private):**
  - `private final List<Book> books` (`ArrayList`)
  - `private final Map<String, Book> bookById` (`HashMap`, keyed by uppercase Book ID)
  - `private final List<Member> members` (`ArrayList`)
  - `private final Map<String, Member> memberById` (`HashMap`, keyed by uppercase Member ID)
  - `private final List<IssuedRecord> issuedRecords` (`ArrayList`)
  - `private final Map<String, IssuedRecord> issuedByBookId` (`HashMap`, keyed by uppercase Book ID)
  - `private final FileManager fileManager`
- **Constructors:**
  - `public Library()` — Uses default `data/` directory
  - `public Library(String dataDir)` — Custom data directory (helpful for testing)
- **Public Methods:**
  - `public void loadData()` / `public void saveData()`
  - `public void addBook(Book book)`
  - `public List<Book> getAllBooks()`
  - `public List<Book> getAvailableBooks()`
  - `public Book searchBook(String bookId) throws BookNotFoundException` *(overloaded #1: exact ID)*
  - `public List<Book> searchBook(String query, boolean byTitle)` *(overloaded #2: title or keyword search)*
  - `public void registerMember(Member member)`
  - `public List<Member> getAllMembers()`
  - `public Member findMemberById(String memberId) throws MemberNotFoundException`
  - `@Override public IssuedRecord issueBook(String bookId, String memberId) throws ...`
  - `@Override public double returnBook(String bookId) throws ...`
  - `@Override public double returnBook(String bookId, LocalDate returnDate) throws ...`
  - `public List<IssuedRecord> getIssuedRecords()`
  - `@Override public double calculateFine(LocalDate dueDate, LocalDate returnDate)`
  - `@Override public double calculateFine(long overdueDays)`
  - `public double checkFineForBook(String bookId, LocalDate asOfDate) throws BookNotFoundException, BookUnavailableException`

---

## 4. Package: `exception`

- `BookNotFoundException extends Exception` — Thrown when a `bookId` does not exist in `bookById`.
- `BookUnavailableException extends Exception` — Thrown when attempting to issue an already-issued book, or return/check fine on a book that is not currently issued.
- `MemberNotFoundException extends Exception` — Thrown when a `memberId` does not exist in `memberById`.

---

## 5. Package: `util`

### 5.1 `FileManager` (`public class FileManager`)
- **Fields:** `private final Path booksFile`, `private final Path membersFile`, `private final Path issuedFile`
- **Methods:**
  - `public void ensureDataFilesExist() throws IOException`
  - `public List<Book> loadBooks() throws IOException`
  - `public void saveBooks(List<Book> books) throws IOException`
  - `public List<Member> loadMembers() throws IOException`
  - `public void saveMembers(List<Member> members) throws IOException`
  - `public List<IssuedRecord> loadIssuedRecords() throws IOException`
  - `public void saveIssuedRecords(List<IssuedRecord> records) throws IOException`
  - `private void writeLinesAtomically(Path target, List<String> lines) throws IOException`

### 5.2 `InputValidator` (`public class InputValidator`)
- **Methods:**
  - `public static String readNonEmptyString(Scanner scanner, String prompt)`
  - `public static int readMenuChoice(Scanner scanner, String prompt, int min, int max)`
  - `public static LocalDate readDateOrDefault(Scanner scanner, String prompt, LocalDate defaultDate)`
  - `public static void validateNoDelimiter(String value, String fieldName)`
  - `public static String normalizeId(String id)`

---

## 6. Root Package: `Main` (`public class Main`)
- **Fields:** `private final Library library`, `private final Scanner scanner`
- **Methods:**
  - `public static void main(String[] args)`
  - `private void runMenuLoop()`
  - `private void printMenu()`
  - Dedicated private handler methods for each menu option (`handleAddBook`, `handleDisplayAvailableBooks`, `handleSearchBook`, `handleRegisterMember`, `handleIssueBook`, `handleReturnBook`, `handleDisplayIssuedBooks`, `handleCalculateFine`, `handleDisplayMembers`).
