# Coding Conventions

Consistent Java formatting and naming rules followed across `src/`.

---

## 1. Naming Conventions
- **Packages:** All lowercase (`model`, `service`, `exception`, `util`).
- **Classes & Interfaces:** `PascalCase` nouns/adjectives (`LibraryItem`, `Book`, `IssuedRecord`, `Borrowable`, `FineCalculator`, `FileManager`).
- **Exceptions:** `PascalCase` ending in `Exception` (`BookNotFoundException`, `BookUnavailableException`, `MemberNotFoundException`).
- **Methods & Variables:** `camelCase` (`issueBook`, `calculateFine`, `bookById`, `contactDetails`).
- **Constants (`static final`):** `UPPER_SNAKE_CASE` (`DEFAULT_LOAN_DAYS`, `DAILY_FINE_RATE`, `DELIMITER`).

## 2. Formatting & Style
- **Indentation:** 4 spaces per indent level; no tabs.
- **Braces:** K&R style (opening brace on the same line).
- **Line Length:** Target `<= 100` characters per line.
- **Imports:** Explicit class imports only (avoid wildcard `*` imports where practical) so dependencies are obvious during viva review.
- **Annotations:** Always place `@Override` on overridden/implemented methods for compiler safety and clarity.

## 3. Documentation & Comments
- Add concise Javadoc (`/** ... */`) on every class, interface, constructor, and public method explaining purpose, parameters, return values, and thrown exceptions.
- Use short inline comments only to explain *why* (invariants, edge cases, non-obvious checks), not *what*.
