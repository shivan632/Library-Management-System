# Input Validation Specification

All console inputs and domain arguments are validated before mutating state or writing to disk.

---

## 1. Validation Rules by Input Type

| Input Type | Validation Rule | Handled By | Failure Behavior |
|------------|-----------------|------------|------------------|
| **Menu Choice** | Must parse as integer within `[min, max]` (e.g., `0–9` or `1–2`) | `InputValidator.readMenuChoice(...)` | Prints `"Invalid input. Please enter a number between <min> and <max>."` and re-prompts. |
| **Non-Empty Text** (`Title`, `Author`, `Publisher`, `Name`, `Contact`) | `value != null && !value.trim().isEmpty()` | `InputValidator.readNonEmptyString(...)` | Prints `"Input cannot be empty. Please try again."` and re-prompts. |
| **Delimiter Safety** | Must not contain pipe `\|` or newline `\n` / `\r` | `InputValidator.validateNoDelimiter(...)` | Throws `IllegalArgumentException` (or re-prompts in CLI) so file parsing cannot be corrupted. |
| **Book ID / Member ID** | Non-empty, no delimiter, trimmed and normalized (`UPPERCASE`) for lookup | `InputValidator.normalizeId(...)` | Prevents case-mismatch misses (`b001` vs `B001`) and duplicate keys. |
| **Duplicate IDs** | `bookById.containsKey(id)` / `memberById.containsKey(id)` checked before insert | `Library.addBook(...)`, `Library.registerMember(...)` | Throws `IllegalArgumentException("Book/Member ID already exists.")`; caught and displayed in `Main`. |
| **Dates (`YYYY-MM-DD`)** | Blank input uses `defaultDate` (`LocalDate.now()`); non-blank must match `ISO_LOCAL_DATE` | `InputValidator.readDateOrDefault(...)` | Catches `DateTimeParseException`, prints expected format `YYYY-MM-DD`, and re-prompts. |
| **Return Date vs Issue Date** | `returnDate` must not be before `issueDate` | `Library.returnBook(bookId, returnDate)` | Throws `IllegalArgumentException("Return date cannot be before issue date.")`. |
| **Fine / Overdue Days** | `overdueDays` clamped to `>= 0` (`Math.max(0L, days)`) | `Library.calculateFine(...)` | Guarantees fine is never negative (`>= ₹0.00`). |

---

## 2. `Scanner` Safety Rule
Never mix `scanner.nextInt()` with `scanner.nextLine()`. All prompts read full lines via `scanner.nextLine().trim()` and parse explicitly via `Integer.parseInt(...)`, preventing leftover-newline skipping bugs and `InputMismatchException` loops.
