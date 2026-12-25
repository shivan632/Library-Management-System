# Requirements Specification

All requirements below are derived directly from the OOPJ Lab Work Examination guidelines.

---

## A. Functional Requirements (9 Core Features)

- [ ] **FR-1: Add New Books**
  - Capture `Book ID`, `Title`, `Author`, `Publisher`, and `Availability` status (default available on creation).
  - Reject duplicate Book IDs and blank required fields.
- [ ] **FR-2: Display All Available Books**
  - Filter and display only books currently marked available (`isAvailable == true`) in a readable tabular format.
  - Handle the empty/none-available case gracefully.
- [ ] **FR-3: Search for a Book (by Book ID or Title)**
  - Support exact lookup by `Book ID` and case-insensitive exact/partial search by `Title` (demonstrating method overloading).
  - Display clear feedback when no matching book is found.
- [ ] **FR-4: Register Library Members**
  - Capture `Member ID`, `Name`, and `Contact Details`.
  - Reject duplicate Member IDs and empty/invalid inputs.
- [ ] **FR-5: Issue a Book to a Registered Member**
  - Verify both the `Book ID` and `Member ID` exist.
  - Verify the book is currently available; throw/handle `BookUnavailableException` if already issued.
  - Mark the book unavailable, record `IssuedRecord` (book ID, member ID, issue date, due date), and persist state.
- [ ] **FR-6: Return an Issued Book and Update Availability**
  - Verify the book is currently issued in active records.
  - Compute any applicable late fine at return time, mark the book available again, and remove/close the active issue record.
- [ ] **FR-7: Display Currently Issued Books**
  - List all active `IssuedRecord` entries showing Book ID, Book Title, Member ID, Member Name, Issue Date, and Due Date.
- [ ] **FR-8: Calculate and Display Applicable Late Return Fines**
  - Calculate overdue days beyond the allowed loan period and display the fine amount (e.g., ₹10/day after 14 days), both on return and via a fine-check option.
- [ ] **FR-9: Maintain Book and Member Records Using Appropriate Java Data Structures & File Persistence**
  - Store and manage records in memory with `ArrayList` and `HashMap` and persist them to `data/books.txt`, `data/members.txt`, and `data/issued.txt`.

---

## B. Technical & OOP Concept Requirements (11 Mandatory Concepts)

- [ ] **OOP-1: Classes and Objects** — Distinct domain/service/utility classes (`Book`, `Member`, `LibraryItem`, `IssuedRecord`, `Library`, `FileManager`, `Main`) instantiated as objects.
- [ ] **OOP-2: Encapsulation** — `private` fields with controlled `public` getters/setters and validation logic.
- [ ] **OOP-3: Inheritance** — `Book` extends abstract `LibraryItem` (and/or `Member` / `IssuedRecord` hierarchy where appropriate).
- [ ] **OOP-4: Polymorphism (Method Overloading & Overriding)**
  - *Overloading:* Multiple `searchBook(...)` signatures (e.g., by ID vs. by Title, or overloaded constructors / `calculateFine` variants).
  - *Overriding:* `@Override` of abstract/base methods (`displayDetails()`, `getItemType()`, `toString()`, `issueBook()`, `returnBook()`, `calculateFine()`).
- [ ] **OOP-5: Abstraction** — Abstract class `LibraryItem` defining common attributes and abstract contract methods.
- [ ] **OOP-6: Interfaces** — `Borrowable` and `FineCalculator` interfaces implemented by service/model classes.
- [ ] **OOP-7: Constructors** — Parameterized (and overloaded/default where useful) constructors using `super(...)` and `this(...)`.
- [ ] **OOP-8: Access Modifiers** — Deliberate use of `private`, `protected`, `public`, and package-private where appropriate.
- [ ] **OOP-9: Arrays / ArrayList (and Collections)** — `ArrayList` for ordered collections/listings and `HashMap` for O(1) ID lookups (plus `String[]` during file parsing).
- [ ] **OOP-10: Exception Handling** — Custom checked/unchecked exceptions (`BookNotFoundException`, `BookUnavailableException`, `MemberNotFoundException`) plus `try-catch-finally` / `try-with-resources` for `IOException`, `NumberFormatException`, and `InputMismatchException`.
- [ ] **OOP-11: File Handling** — Reading and writing records with `java.io` / `java.nio.file` (`BufferedReader`, `BufferedWriter`, `File`, etc.) across `books.txt`, `members.txt`, and `issued.txt`.

---

## C. Deliverable Requirements

- [ ] Complete `.java` source files organized cleanly under `src/`.
- [ ] Project Report (`docs/Project_Report.pdf`) covering all 11 required sections from the coordinator's email.
- [ ] Email submission to `pratik.shrivastava@mail.jiit.ac.in` with subject `OOPJ Lab Project – <Your Name> – <Enrolment No.>` by **25 December 2026**.
- [ ] Google Form (`https://forms.gle/hqxggSmshdPpL2PE6`) completed by **25 December 2026**.
- [ ] Viva readiness (live demo + explanation of OOP design and code).
