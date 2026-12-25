# State Diagram

Defines valid lifecycle states and transitions for `Book` and `Member` entities.

---

## 1. Book Lifecycle States

```text
  [Add New Book]
        │
        ▼
  +-----------+    issueBook(bookId, memberId)     +--------+
  | AVAILABLE | ---------------------------------> | ISSUED |
  +-----------+                                    +--------+
        ▲                                              │
        │        returnBook(bookId, returnDate)        │
        +----------------------------------------------+
                 (calculates fine, removes IssuedRecord)
```

### State Rules
- **`AVAILABLE` (`available = true`):**
  - Appears in "Display All Available Books".
  - Eligible for `issueBook(...)`.
  - Cannot be returned (`returnBook` throws `BookUnavailableException`) and has no active fine.
- **`ISSUED` (`available = false`):**
  - Excluded from "Display All Available Books".
  - Has exactly one matching active `IssuedRecord` in `issuedRecords` / `issuedByBookId`.
  - Cannot be issued again (`issueBook` throws `BookUnavailableException`).
  - Eligible for `returnBook(...)` and `checkFineForBook(...)`.

---

## 2. IssuedRecord & Fine States

```text
  [Issued on D] ──(asOfDate <= D + 14)──> [ON TIME (Overdue = 0d, Fine = ₹0)]
        │
        └──(asOfDate > D + 14)──────────> [OVERDUE (Overdue = k days, Fine = ₹10 * k)]
                                                │
                                      [returnBook() settles record]
                                                ▼
                                        [Record Closed / Removed]
```

---

## 3. Member Lifecycle States

```text
  [Register Member]
        │
        ▼
  +------------+
  | REGISTERED |  (May hold 0 or more active IssuedRecords)
  +------------+
        │
        ├──> Active Loans == 0  (No active books borrowed)
        └──> Active Loans >= 1  (Currently holds 1+ issued books)
```

### Member Rules
- A member must be in `REGISTERED` state before any book can be issued to their `memberId`.
- Member IDs are unique (`memberById` prevents duplicate registration).
- A registered member can borrow multiple distinct available books concurrently.
