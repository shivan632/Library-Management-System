# Exception Handling Specification

Defines every custom and built-in exception used across the application, where it is thrown, and where it is caught.

---

## 1. Custom Exceptions (`src/exception/`)

All custom exceptions extend `java.lang.Exception` (checked exceptions) so callers must explicitly handle or propagate domain failures.

| Exception Class | When Thrown | Thrown By | Caught By |
|-----------------|-------------|-----------|-----------|
| `BookNotFoundException` | `bookId` does not exist in `bookById` | `Library.searchBook(bookId)`, `Library.issueBook(...)`, `Library.returnBook(...)`, `Library.checkFineForBook(...)` | `Main` menu handlers → prints error and returns to menu |
| `BookUnavailableException` | Issuing a book where `isAvailable() == false`, or returning/checking fine on a book not currently in `issuedByBookId` | `Library.issueBook(...)`, `Library.returnBook(...)`, `Library.checkFineForBook(...)` | `Main` menu handlers → prints error and returns to menu |
| `MemberNotFoundException` | `memberId` does not exist in `memberById` | `Library.issueBook(...)`, `Library.findMemberById(...)` | `Main` menu handlers → prints error and returns to menu |

---

## 2. Standard Java Exceptions Handled

| Exception | Trigger | Where Caught & Handled |
|-----------|---------|------------------------|
| `IOException` | Disk read/write failure, permission issue, missing directory | `Library.loadData()` / `Library.saveData()` / `Main` → reports clear file I/O error message; prevents raw crash. |
| `NumberFormatException` | Non-numeric menu selection (`"abc"`, `""`) | `InputValidator.readMenuChoice(...)` → catches and re-prompts cleanly. |
| `DateTimeParseException` | Invalid date string (`"2026/12/31"`, `"15-12-2026"`) | `InputValidator.readDateOrDefault(...)` and `FileManager` (when loading `issued.txt`) → re-prompts in CLI or skips malformed line with warning on load. |
| `IllegalArgumentException` | Duplicate ID, pipe `\|` delimiter in field, null arguments, `returnDate < issueDate` | `Main` menu handlers → prints validation reason and keeps existing state intact. |
| `NoSuchElementException` / EOF | `stdin` closed unexpectedly (e.g., Ctrl+D / piped test end) | `Main.runMenuLoop()` → breaks loop gracefully, saves state, and exits. |

---

## 3. Resource Management
All file streams (`BufferedReader`, `BufferedWriter`) use **try-with-resources** (`try (BufferedReader reader = Files.newBufferedReader(...)) { ... }`), guaranteeing automatic closure even when exceptions occur.
