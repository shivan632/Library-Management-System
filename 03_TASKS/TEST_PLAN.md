# Test Plan

Manual and scripted verification cases covering all 9 functional requirements, exception paths, fine rules, and file persistence.

---

## 1. Functional Test Cases

| TC ID | Scenario | Input / Action | Expected Result |
|-------|----------|----------------|-----------------|
| **TC-01** | Startup load from seed files | Launch `java -cp out Main` with populated `data/*.txt` | Loads all books, members, and issued records with zero warnings; menu appears. |
| **TC-02** | Add new book (valid) | Option `1` → `B016`, `Java Concurrency in Practice`, `Brian Goetz`, `Addison-Wesley` | Book added, `available = true`, saved to `data/books.txt`. |
| **TC-03** | Add duplicate book ID | Option `1` → `B001`, ... | Rejected with clear duplicate ID message; catalog unchanged. |
| **TC-04** | Display available books | Option `2` | Shows only books with `available = true`; issued books are omitted. |
| **TC-05** | Search book by ID (found) | Option `3` → `1` → `B001` (lowercase `b001` also works) | Displays full details and current availability of `B001`. |
| **TC-06** | Search book by ID (missing) | Option `3` → `1` → `B999` | Catches `BookNotFoundException` and prints `"Book with ID 'B999' not found."`. |
| **TC-07** | Search book by Title | Option `3` → `2` → `java` | Case-insensitive match returns all books containing `"java"` in title. |
| **TC-08** | Register member (valid) | Option `4` → `M006`, `Rohan Gupta`, `9811223344` | Member registered and persisted in `data/members.txt`. |
| **TC-09** | Register duplicate member ID | Option `4` → `M001`, ... | Rejected with duplicate Member ID message. |
| **TC-10** | Issue available book | Option `6` → available `Book ID`, valid `Member ID` | Book marked unavailable; `IssuedRecord` added with `dueDate = issueDate + 14 days`; files updated. |
| **TC-11** | Issue already-issued book | Option `6` → already issued `Book ID`, valid `Member ID` | Catches `BookUnavailableException`; prints `"Book '...' is currently unavailable."`. |
| **TC-12** | Issue to unknown member | Option `6` → available `Book ID`, `M999` | Catches `MemberNotFoundException`; book remains available. |
| **TC-13** | Display currently issued books | Option `8` | Lists all active `IssuedRecord` entries with Book Title, Member Name, Issue Date, Due Date. |
| **TC-14** | Return book on time (no fine) | Option `7` → issued `Book ID`, return date `<= dueDate` | Book marked available; `IssuedRecord` removed; displays `Late Fine: ₹0.00`. |
| **TC-15** | Return book late (fine due) | Option `7` → issued `Book ID`, return date = `dueDate + 5 days` | Displays `Overdue Days: 5`, `Late Fine: ₹50.00`; book becomes available; record removed. |
| **TC-16** | Return unissued book | Option `7` → available `Book ID` | Catches `BookUnavailableException`; prints `"Book '...' is not currently issued."`. |
| **TC-17** | Check fine without returning | Option `9` → overdue `Book ID`, as-of date `dueDate + 3 days` | Displays `Overdue Days: 3`, `Applicable Fine: ₹30.00`; book stays issued. |
| **TC-18** | Persistence across restarts | Add book + issue book → Option `0` (Exit) → Restart app | Newly added book and issued record appear immediately after restart. |

---

## 2. Input Validation & Resilience Tests

| TC ID | Scenario | Input / Action | Expected Result |
|-------|----------|----------------|-----------------|
| **TC-19** | Non-numeric menu choice | Enter `abc` or `99` at main menu | Prints `"Invalid input. Please enter a number between 0 and 9."`; does not crash. |
| **TC-20** | Empty required field | Press Enter on Book Title or Member Name | Re-prompts `"Input cannot be empty."` |
| **TC-21** | Delimiter in input | Enter `Book|Title` containing `\|` | Rejected cleanly by `InputValidator` with message disallowing `\|`. |
| **TC-22** | Invalid date format | Enter `15-12-2026` instead of `YYYY-MM-DD` | Re-prompts with expected `YYYY-MM-DD` format message. |
| **TC-23** | Missing `data/` files on startup | Run with empty/deleted `data/` directory | Auto-creates empty `books.txt`, `members.txt`, `issued.txt` and starts normally. |
