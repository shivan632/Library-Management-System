# Main Application Flow

This document defines the end-to-end execution lifecycle of `Main.java` from startup to shutdown.

---

## 1. Lifecycle Sequence

```text
[Start JVM: Main.main()]
        │
        ▼
[Initialize Library("data") & Scanner(System.in)]
        │
        ▼
[Startup Load: library.loadData()]
  ├── FileManager.ensureDataFilesExist()
  ├── Load data/books.txt   ──> books (ArrayList) + bookById (HashMap)
  ├── Load data/members.txt ──> members (ArrayList) + memberById (HashMap)
  ├── Load data/issued.txt  ──> issuedRecords (ArrayList) + issuedByBookId (HashMap)
  └── Library.reconcileState() (sync Book.available with active IssuedRecord entries)
        │
        ▼
[Enter Interactive Menu Loop (running = true)]
  ├── printMenu()
  ├── InputValidator.readMenuChoice(scanner, "Enter your choice (0-9): ", 0, 9)
  ├── switch (choice) -> dispatch to handle*() method
  │     ├── Mutating operations (add/register/issue/return) auto-save immediately
  │     └── Exceptions caught cleanly; error message printed; loop continues
  └── If choice == 0 -> running = false
        │
        ▼
[Shutdown Save: library.saveData()]
  ├── FileManager.saveBooks(books)
  ├── FileManager.saveMembers(members)
  └── FileManager.saveIssuedRecords(issuedRecords)
        │
        ▼
[Close Scanner & Print Goodbye Message]
        │
        ▼
[Exit (Code 0)]
```

---

## 2. Startup & Shutdown Guarantees
1. **Resilient Startup:** If `data/` or any `.txt` file is missing on first launch, `FileManager.ensureDataFilesExist()` creates them instead of throwing a fatal `FileNotFoundException`. If an `IOException` still occurs (e.g., permission error), `Main` prints a clear diagnostic message and exits cleanly without an unhandled stack trace.
2. **Immediate + Shutdown Persistence:** Every state-changing command (`Add Book`, `Register Member`, `Issue Book`, `Return Book`) triggers `library.saveData()` immediately after success so unexpected termination (e.g., Ctrl+C) does not lose recent transactions, and option `0` performs a final save before exit.
3. **Single `Scanner` Instance:** One `Scanner(System.in)` is shared across the session and read strictly line-by-line (`nextLine()`) to eliminate newline-buffer skipping bugs.
