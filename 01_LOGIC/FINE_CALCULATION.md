# Fine Calculation Specification

## 1. Policy Constants
Defined in `src/service/FineCalculator.java`:
- **`DEFAULT_LOAN_DAYS`** = `14` days (standard borrowing period)
- **`DAILY_FINE_RATE`** = `₹10.0` (`10.0` per overdue day)

When a book is issued on `issueDate`:
```text
dueDate = issueDate.plusDays(14)
```

---

## 2. Calculation Formula
Given `dueDate` and `returnDate` (or `asOfDate` when previewing fines):

```text
rawDays     = ChronoUnit.DAYS.between(dueDate, returnDate)
overdueDays = Math.max(0, rawDays)
fineAmount  = overdueDays * DAILY_FINE_RATE
```

- **Overloaded Signature 1 (`calculateFine(LocalDate dueDate, LocalDate returnDate)`):** Computes `overdueDays` using `ChronoUnit.DAYS.between` and delegates to Signature 2.
- **Overloaded Signature 2 (`calculateFine(long overdueDays)`):** Returns `Math.max(0L, overdueDays) * DAILY_FINE_RATE`.

---

## 3. Worked Examples

| Issue Date | Due Date (+14d) | Return Date | Raw Days | Overdue Days | Applicable Fine |
|------------|-----------------|-------------|----------|--------------|-----------------|
| `2026-12-01` | `2026-12-15` | `2026-12-10` | `-5` | `0` | `₹0.00` |
| `2026-12-01` | `2026-12-15` | `2026-12-15` | `0` | `0` | `₹0.00` |
| `2026-12-01` | `2026-12-15` | `2026-12-16` | `1` | `1` | `₹10.00` |
| `2026-12-01` | `2026-12-15` | `2026-12-20` | `5` | `5` | `₹50.00` |
| `2026-11-20` | `2026-12-04` | `2026-12-15` | `11` | `11` | `₹110.00` |

---

## 4. Edge Cases & Handling
1. **Same-day or Early Return (`returnDate <= dueDate`):** `ChronoUnit.DAYS.between` returns `<= 0`; clamped to `0` via `Math.max(0, ...)`. Never produces a negative fine.
2. **Return Date Earlier Than Issue Date (manual test input):** Validation in `Library.returnBook(bookId, returnDate)` rejects `returnDate.isBefore(record.getIssueDate())` with `IllegalArgumentException`.
3. **Null Dates:** `Objects.requireNonNull` / guard throws `IllegalArgumentException` if `dueDate` or `returnDate` is `null`.
4. **Checking Fine Without Returning:** Menu option "Calculate / Check Late Return Fine" lets the user inspect current overdue status and fine for any issued book (using today's date or a specified check date) without altering availability.
5. **Interactive Return Date Option for Demo/Testing:** During "Return Book", the CLI defaults to `LocalDate.now()` when the user presses Enter, or accepts an optional `YYYY-MM-DD` date so overdue fines can be tested and demonstrated live during the viva.
