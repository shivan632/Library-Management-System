# Library Management System using Java

A menu-driven, persistent console application built in pure **Java SE (JDK 17+)** with zero external dependencies for the **Object Oriented Programming using JAVA Lab (OOPJ)** examination (**MCA-2026 Semester 1, JIIT CDOE**).

---

## Features

1. **Add New Books** — Register books with `Book ID`, `Title`, `Author`, `Publisher`, and `Availability` (with duplicate ID and delimiter checks).
2. **Display All Available Books** — Clean tabular view of all currently available books on the shelf.
3. **Search Book (by ID or Title)** — Exact `O(1)` lookup by `Book ID` or case-insensitive keyword search by `Title`.
4. **Register Library Members** — Store `Member ID`, `Name`, and `Contact Details` with duplicate ID protection.
5. **Display Registered Members** — Tabular listing of all registered library patrons.
6. **Issue a Book** — Assigns an available book to a registered member with a **14-day loan period** and updates availability.
7. **Return an Issued Book** — Computes any applicable late fine, restores availability, and closes the active issue record.
8. **Display Currently Issued Books** — Shows all active loans with Book Title, Member Name, Issue Date, Due Date, and live fine status.
9. **Calculate / Check Late Return Fine** — Evaluates overdue days and calculates fines at **Rs. 10.00/day** after 14 days without needing to return the book immediately.
10. **Atomic File Persistence** — Automatically loads and saves records across runs in UTF-8 pipe-delimited files (`data/books.txt`, `data/members.txt`, `data/issued.txt`).

---

## OOP & Java Concepts Demonstrated

| Concept | Implementation |
|---|---|
| **Classes & Objects** | `Book`, `Member`, `IssuedRecord`, `Library`, `FileManager`, `InputValidator`, `Main` |
| **Encapsulation** | `private` fields with validating getters/setters in `Book`, `Member`, `IssuedRecord`, and unmodifiable collection views in `Library` |
| **Inheritance** | `Book extends LibraryItem`; custom checked exceptions extend `Exception` |
| **Abstraction** | `abstract class LibraryItem` defining `getItemType()` and `displayDetails()` |
| **Interfaces** | `Borrowable` and `FineCalculator` implemented by `Library` |
| **Polymorphism (Overloading)** | Overloaded `searchBook(...)`, `returnBook(...)`, `calculateFine(...)`, and chained constructors (`this(...)`, `super(...)`) |
| **Polymorphism (Overriding)** | `@Override` methods in `Book` (`getItemType`, `displayDetails`, `toString`) and `Library` (`issueBook`, `returnBook`, `calculateFine`) |
| **Access Modifiers** | Deliberate use of `public`, `protected` (`LibraryItem` fields), and `private` |
| **Collections & Arrays** | `ArrayList` for ordered listing/persistence, `HashMap` for `O(1)` ID lookups, and `String[]` for file token parsing |
| **Exception Handling** | Custom checked exceptions (`BookNotFoundException`, `BookUnavailableException`, `MemberNotFoundException`) + `try-with-resources` & input validation |
| **File Handling** | UTF-8 `BufferedReader` / `BufferedWriter` and atomic `Files.move` via temporary sibling files |

---

## Project Structure

```text
Library-Management-System/
├── 00_PLANNING/              # Overview, requirements, goals, scope, risks
├── 01_LOGIC/                 # Class design, OOP map, data structures, fine & file specs
├── 02_FLOW/                  # Lifecycle, module call graphs, menu UI, state diagrams
├── 03_TASKS/                 # Task breakdown, build order, test plan, checklist
├── 04_SECURITY/              # Input validation, exceptions, safe file I/O, data integrity
├── 05_AGENT_CONTEXT/         # Coding conventions, glossary, decision log
├── src/
│   ├── exception/            # BookNotFoundException, BookUnavailableException, MemberNotFoundException
│   ├── model/                # LibraryItem (abstract), Book, Member, IssuedRecord
│   ├── service/              # Borrowable, FineCalculator, Library
│   ├── util/                 # FileManager, InputValidator
│   └── Main.java             # Entry point & menu-driven CLI
├── data/
│   ├── books.txt             # Seed catalog (16 books)
│   ├── members.txt           # Sample registered members
│   └── issued.txt            # Sample active issue records
├── docs/
│   ├── Class_Diagram.png     # UML Class Diagram
│   ├── Flowchart.png         # Program Control Flowchart
│   └── Project_Report.pdf    # Complete OOPJ Lab Project Report
├── output/screenshots/       # Captured console output screenshots
├── build.sh                  # Linux/macOS compile script
├── run.bat                   # Windows compile & run script
└── README.md
```

---

## Prerequisites & How to Run

- **Java Development Kit (JDK) 17 or higher** (uses only the Java Standard Library).

### Windows (`cmd` / PowerShell)
```bat
run.bat
```
Or compile and run manually:
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

### Linux / macOS (`bash`)
```bash
chmod +x build.sh
./build.sh
java -cp out Main
```

---

## Persistence Format & Fine Policy

All files in `data/` are UTF-8 pipe-delimited (`|`) text files:
- `data/books.txt`: `bookId|title|author|publisher|available`
- `data/members.txt`: `memberId|name|contactDetails`
- `data/issued.txt`: `bookId|memberId|issueDate|dueDate` (ISO-8601 `YYYY-MM-DD`)

**Late Fine Rule:**
- Standard loan duration: **14 days** (`FineCalculator.DEFAULT_LOAN_DAYS`)
- Overdue fine rate: **Rs. 10.00 per day** (`FineCalculator.DAILY_FINE_RATE`), clamped at `>= 0` (`Math.max(0, overdueDays) * 10.0`).

---

## Architecture & Output Previews

### UML Class Diagram
![UML Class Diagram](docs/Class_Diagram.png)

### Program Flowchart
![Program Flowchart](docs/Flowchart.png)

### Sample Console Output
![Main Menu & Available Books](output/screenshots/01_main_menu_and_available_books.png)
![Fine Calculation & Return](output/screenshots/05_return_and_fine_calculation.png)

---

## Author

- **Shivan Mishra** — MCA-2026 (CDOE), Jaypee Institute of Information Technology (JIIT), Noida
- **GitHub:** [@shivan632](https://github.com/shivan632)
