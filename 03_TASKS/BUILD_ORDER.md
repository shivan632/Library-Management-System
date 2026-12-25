# Build Order

Follow this dependency-ordered sequence so every step compiles cleanly without forward-reference errors.

---

## Step 1: Custom Exceptions (`src/exception/`)
1. `src/exception/BookNotFoundException.java`
2. `src/exception/BookUnavailableException.java`
3. `src/exception/MemberNotFoundException.java`
- *Depends on:* Java standard library only.

## Step 2: Domain Models (`src/model/`) & Service Interfaces (`src/service/`)
1. `src/service/FineCalculator.java` *(constants + fine contract)*
2. `src/model/LibraryItem.java` *(abstract base class)*
3. `src/model/Book.java` *(extends `LibraryItem`)*
4. `src/model/Member.java`
5. `src/model/IssuedRecord.java` *(uses `FineCalculator.DEFAULT_LOAN_DAYS`)*
6. `src/service/Borrowable.java` *(references `IssuedRecord` and custom exceptions)*
- *Depends on:* Step 1.

## Step 3: Utilities (`src/util/`)
1. `src/util/InputValidator.java`
2. `src/util/FileManager.java`
- *Depends on:* Step 2 (`Book`, `Member`, `IssuedRecord`).

## Step 4: Core Manager (`src/service/Library.java`)
1. `src/service/Library.java`
- *Depends on:* Steps 1, 2, and 3.

## Step 5: Entry Point (`src/Main.java`)
1. `src/Main.java`
- *Depends on:* Steps 1–4.

## Step 6: Seed Data & Build/Run Scripts
1. `data/books.txt` (15+ books)
2. `data/members.txt` (5+ sample members)
3. `data/issued.txt` (active + overdue sample issue records)
4. `run.bat` and `build.sh`
5. `README.md`

## Step 7: Compile, Execute Test Plan & Capture Screenshots
```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out -sourcepath src src/Main.java
java -cp out Main
```
- Run all cases in `03_TASKS/TEST_PLAN.md` and save screenshots to `output/screenshots/`.

## Step 8: Diagrams & Project Report
1. `docs/Class_Diagram.png`
2. `docs/Flowchart.png`
3. `docs/Project_Report.pdf`
