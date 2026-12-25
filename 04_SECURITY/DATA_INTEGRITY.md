# Data Integrity Rules

Domain invariants enforced by `Library` and entity classes so in-memory state and persisted files remain consistent at all times.

---

## 1. Core Integrity Rules

1. **No Issuing Unavailable Books:**
   - Before issuing `bookId`, `Library.issueBook(bookId, memberId)` checks `book.isAvailable()` and `!issuedByBookId.containsKey(key)`.
   - If already issued, throws `BookUnavailableException`.
2. **No Issuing to Unregistered Members:**
   - `memberId` must exist in `memberById`; otherwise throws `MemberNotFoundException`.
3. **No Returning Unissued Books:**
   - `Library.returnBook(bookId, returnDate)` requires `bookId` to exist in both `bookById` and `issuedByBookId`.
   - If the book is currently on the shelf (`available == true`), throws `BookUnavailableException`.
4. **Unique Normalized Identifiers:**
   - `Book ID` and `Member ID` keys are normalized (`trim().toUpperCase(Locale.ROOT)`).
   - `b001` and `B001` resolve to the same record and cannot be registered twice.
5. **Dual-Collection Synchronization:**
   - Every add/remove updates both `ArrayList` and `HashMap` atomically within the same method.
   - Example: `issueBook` only adds to `issuedRecords` and `issuedByBookId` after `book.setAvailable(false)` and validation pass.
6. **Chronological Date Integrity:**
   - `IssuedRecord` requires `dueDate >= issueDate` (default `issueDate.plusDays(14)`).
   - `returnBook` rejects `returnDate.isBefore(record.getIssueDate())`.
7. **Startup Reconciliation (`Library.reconcileState()`):**
   - After loading `books.txt`, `members.txt`, and `issued.txt`:
     - Any `IssuedRecord` whose `bookId` or `memberId` no longer exists is flagged with a warning and discarded from active issued records so dangling references cannot crash display/return operations.
     - Any `Book` referenced by a valid active `IssuedRecord` has `book.setAvailable(false)` enforced.
     - Any `Book` NOT referenced by any active `IssuedRecord` has `book.setAvailable(true)` enforced.
     - Duplicate `bookId` entries in `issued.txt` are deduplicated safely.
8. **Save Only After Valid Mutation:**
   - If validation or an exception fails mid-operation, in-memory state is never partially mutated before throwing, preventing invalid state from being saved to disk.
