# Project Risks & Mitigations

| ID | Risk | Likelihood | Impact | Mitigation Strategy |
|----|------|------------|--------|---------------------|
| **R-1** | **Data file corruption or partial writes** if the app exits unexpectedly during save | Medium | High | Write to a temporary file first and atomically move/replace the target file (`Files.move` with `REPLACE_EXISTING`), and save immediately after state-changing operations as well as on clean exit. |
| **R-2** | **Delimiter collision in text files** (e.g., book title containing `\|` or `,`) | Medium | Medium | Use pipe `\|` as delimiter and sanitize/reject or escape delimiter characters in `InputValidator` / `FileManager` before saving. |
| **R-3** | **Missing or malformed `data/*.txt` files** on first run or manual edit | Medium | High | Auto-create `data/` directory and missing files on startup; skip malformed lines with a warning log instead of crashing the entire load process. |
| **R-4** | **Duplicate `Book ID` or `Member ID`** causing overwritten records in `HashMap` | High | High | Validate uniqueness before inserting into both `ArrayList` and `HashMap`; reject duplicates with a clear error message. |
| **R-5** | **State desynchronization** between `books.txt` (`available` flag) and `issued.txt` | Medium | High | Keep `Library` as the single source of truth; on load, cross-check `issued.txt` against `books.txt` to ensure issued books are marked unavailable, and save affected files together. |
| **R-6** | **Fine calculation edge cases** (same-day return, negative days, custom test dates, overdue > 0) | Medium | Medium | Clamp overdue days with `Math.max(0, ChronoUnit.DAYS.between(dueDate, returnDate))` so early/on-time returns always yield `0` fine; support simulated/explicit return date testing or clear due-date fixtures in `issued.txt` for demonstration. |
| **R-7** | **`Scanner` newline/buffer bugs & `InputMismatchException`** on menu input | High | Medium | Read all console lines via `scanner.nextLine().trim()` and parse integers safely inside `InputValidator` rather than mixing `nextInt()` and `nextLine()`. |
| **R-8** | **OOP concepts appearing superficial in viva** | Low | High | Map all 11 OOP concepts explicitly in `01_LOGIC/OOP_CONCEPTS_MAP.md` and ensure each concept plays a genuine structural role in `src/`. |
| **R-9** | **Missing deadline (25 Dec 2026) or incomplete report sections** | Low | Critical | Track every report section and submission item (email + Google Form) in `03_TASKS/CHECKLIST.md`. |
