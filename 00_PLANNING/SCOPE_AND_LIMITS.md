# Scope and Limits

## 1. In-Scope
- **Platform & Runtime:** Console-based (CLI) Java application targeting **JDK 17+** using only the Java Standard Library (`java.base`: `java.util`, `java.io`, `java.nio.file`, `java.time`).
- **Core Domain Entities:**
  - `Book` (extending abstract `LibraryItem`): Book ID, Title, Author, Publisher, Availability.
  - `Member`: Member ID, Name, Contact Details.
  - `IssuedRecord`: Book ID, Member ID, Issue Date, Due Date (plus computed overdue/fine status).
- **Core Workflows:**
  - Add new books and register new members.
  - Display available books and currently issued books.
  - Search books by Book ID or Title.
  - Issue books, return books, and calculate late return fines.
- **Persistence:** Plain-text delimited files in `data/` (`books.txt`, `members.txt`, `issued.txt`) loaded on startup and saved on mutation/exit.
- **Documentation & Submission:** Planning docs, UML Class Diagram, Flowchart, Console Screenshots, PDF Project Report, and build/run scripts.

## 2. Out-of-Scope
- **No GUI / Web Frontend:** No Swing, JavaFX, AWT, or web interface (console menu-driven UI only, as expected for OOPJ lab).
- **No External Database:** No MySQL, PostgreSQL, SQLite, or JDBC drivers; persistence is strictly Java File Handling.
- **No External Third-Party Libraries:** No Maven/Gradle dependencies (no Jackson, Gson, Apache Commons, JUnit jars, etc.).
- **No Multi-User Authentication / Networking:** Single-operator local console session; no login system, role-based access control, sockets, or client-server architecture.
- **No Multi-Copy Inventory Per Book ID:** Each `Book ID` represents a single distinct book copy (`available = true/false`), matching the prompt's per-book availability model.
- **No Email/SMS Notifications:** Contact details are stored for member identification, not used for external messaging.

## 3. Assumptions & Constraints
- All dates use ISO-8601 (`YYYY-MM-DD`) via `java.time.LocalDate` for clean parsing and deterministic overdue calculation.
- Field values must avoid the chosen file delimiter (e.g., `|` or escaped appropriately) to keep text-file serialization reliable.
- Fine calculation is deterministic and configurable via constants (e.g., loan period = 14 days, fine rate = ₹10/day).
