# Task Breakdown

Each class, utility, and deliverable broken into small, independently verifiable units.

---

## Unit 1: Custom Exceptions (`src/exception/`)
- [ ] **T-1.1:** `BookNotFoundException.java` — Checked exception with message constructor.
- [ ] **T-1.2:** `BookUnavailableException.java` — Checked exception with message constructor.
- [ ] **T-1.3:** `MemberNotFoundException.java` — Checked exception with message constructor.
- **Verification:** Compiles cleanly standalone with `javac`.

## Unit 2: Domain Models (`src/model/`)
- [ ] **T-2.1:** `LibraryItem.java` — Abstract base class with `protected` fields (`id`, `title`, `available`), constructors, getters/setters, abstract `getItemType()` and `displayDetails()`.
- [ ] **T-2.2:** `Book.java` — Extends `LibraryItem`, adds `private author`, `private publisher`, overloaded constructors (`super(...)`), overrides `getItemType()`, `displayDetails()`, `toString()`.
- [ ] **T-2.3:** `Member.java` — Encapsulated `memberId`, `name`, `contactDetails`, overloaded constructors (`this(...)`), `displayDetails()`, `toString()`.
- [ ] **T-2.4:** `IssuedRecord.java` — Encapsulated `bookId`, `memberId`, `issueDate`, `dueDate`, overloaded constructors, `isOverdue(LocalDate)`, `toString()`.
- **Verification:** Compiles cleanly; all getters/setters and `toString()` behave as specified.

## Unit 3: Service Contracts (`src/service/`)
- [ ] **T-3.1:** `Borrowable.java` — Interface declaring `issueBook(...)` and overloaded `returnBook(...)`.
- [ ] **T-3.2:** `FineCalculator.java` — Interface defining `DEFAULT_LOAN_DAYS = 14`, `DAILY_FINE_RATE = 10.0`, and overloaded `calculateFine(...)`.
- **Verification:** Compiles cleanly against `model` and `exception`.

## Unit 4: Utilities (`src/util/`)
- [ ] **T-4.1:** `InputValidator.java` — Safe line-based `Scanner` helpers (`readNonEmptyString`, `readMenuChoice`, `readDateOrDefault`), delimiter validation, ID normalization.
- [ ] **T-4.2:** `FileManager.java` — `ensureDataFilesExist()`, load/save for `books.txt`, `members.txt`, `issued.txt`, atomic file replacement, malformed-line tolerance.
- **Verification:** Creates `data/` files on missing path; round-trips sample records cleanly.

## Unit 5: Core Library Service (`src/service/Library.java`)
- [ ] **T-5.1:** Manage dual `ArrayList` + `HashMap` storage for books, members, and issued records.
- [ ] **T-5.2:** Implement `loadData()`, `saveData()`, and `reconcileState()`.
- [ ] **T-5.3:** Implement `addBook(...)`, `getAvailableBooks()`, overloaded `searchBook(...)`.
- [ ] **T-5.4:** Implement `registerMember(...)`, `getAllMembers()`, `findMemberById(...)`.
- [ ] **T-5.5:** Implement `Borrowable` (`issueBook`, `returnBook`) and `FineCalculator` (`calculateFine`, `checkFineForBook`).
- **Verification:** All 9 functional operations work programmatically and persist to `data/*.txt`.

## Unit 6: Console UI (`src/Main.java`) & Scripts
- [ ] **T-6.1:** Menu loop, exception boundary, formatted tables for books, members, and issued records.
- [ ] **T-6.2:** Seed data in `data/books.txt` (15+ books), `data/members.txt`, `data/issued.txt` (including 1 overdue sample for fine demo).
- [ ] **T-6.3:** `build.sh`, `run.bat`, and `README.md`.

## Unit 7: Documentation & Submission Artifacts (`docs/`, `output/`)
- [ ] **T-7.1:** Capture console output screenshots in `output/screenshots/`.
- [ ] **T-7.2:** Generate `docs/Class_Diagram.png` and `docs/Flowchart.png`.
- [ ] **T-7.3:** Compile `docs/Project_Report.pdf` covering all 11 required sections.
