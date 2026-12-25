# Context & Decision Log

Running record of key architectural and design decisions made during planning.

| Date | Phase | Decision | Rationale |
|------|-------|----------|-----------|
| 2026-12-15 | Phase 1 (`00_PLANNING`) | Target **JDK 17+** with zero external libraries and console-only CLI | Matches OOPJ Lab rules, runs out-of-the-box with `javac`/`java`, keeps focus on core Java & OOP. |
| 2026-12-15 | Phase 2 (`01_LOGIC`) | `Book extends LibraryItem`; `Library implements Borrowable, FineCalculator` | Demonstrates Abstraction, Inheritance, Interfaces, and Multiple Interface Implementation cleanly without artificial bloat. |
| 2026-12-15 | Phase 2 (`01_LOGIC`) | Dual collections (`ArrayList` + `HashMap`) per entity type | Preserves display/file order (`ArrayList`) while guaranteeing O(1) ID lookup & duplicate prevention (`HashMap`). |
| 2026-12-15 | Phase 2 (`01_LOGIC`) | Fine rule set to **₹10/day after 14-day loan period** | Clear, standard academic rule; clamped at `>= 0` via `Math.max(0, days)` with overloaded `calculateFine` signatures. |
| 2026-12-15 | Phase 2 (`01_LOGIC`) | Text persistence format uses UTF-8 pipe-delimited (`\|`) `.txt` files (`books.txt`, `members.txt`, `issued.txt`) | Avoids comma conflicts in book titles/authors while remaining human-readable for viva inspection. |
| 2026-12-15 | Phase 3 (`02_FLOW`) | 10-item menu (`1`–`9` features + `0` Save & Exit) with optional return/check date prompt (Enter defaults to today) | Covers all 9 syllabus requirements plus viewing members, and allows live overdue-fine testing during viva. |
| 2026-12-15 | Phase 4 (`03_TASKS`) | 8-step dependency-ordered build plan (`exception` → `model`/`service` interfaces → `util` → `Library` → `Main` → `data` → `tests` → `docs`) | Ensures clean incremental compilation with zero forward-reference errors. |
| 2026-12-15 | Phase 5 (`04_SECURITY`) | Use `Scanner.nextLine()` exclusively + atomic temp-file writes + startup `reconcileState()` | Eliminates Java `Scanner` newline bugs, protects against partial file writes, and prevents `books.txt`/`issued.txt` drift. |
