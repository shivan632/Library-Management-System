# Data Structures Specification

This project uses standard `java.util` collections (`ArrayList`, `HashMap`) alongside native Java arrays (`String[]`) to balance ordered display with fast key-based lookups.

---

## 1. Collection Inventory

| Data | Primary Collection | Index Collection | Why Both Are Used |
|------|--------------------|------------------|-------------------|
| **Books** | `ArrayList<Book> books` | `HashMap<String, Book> bookById` | `ArrayList` preserves insertion/catalog order for listing and saving to `books.txt`. `HashMap` gives **O(1)** lookup for duplicate checks, exact ID search, issue, and return. |
| **Members** | `ArrayList<Member> members` | `HashMap<String, Member> memberById` | `ArrayList` preserves registration order for listing/saving. `HashMap` gives **O(1)** validation of `memberId` during registration and book issue. |
| **Issued Records** | `ArrayList<IssuedRecord> issuedRecords` | `HashMap<String, IssuedRecord> issuedByBookId` | `ArrayList` keeps chronological issue order for displaying active loans and saving to `issued.txt`. `HashMap` keyed by `bookId` enables **O(1)** lookup when returning a book or checking its fine. |
| **Parsed File Fields / UI Labels** | `String[]` (fixed array) | — | `line.split("\\|", -1)` returns a `String[]` array of record tokens in `FileManager`; menu headers/separators also use fixed structures where size is known at compile time. |

---

## 2. Complexity Summary

| Operation | Data Structure Used | Time Complexity |
|-----------|---------------------|-----------------|
| Add book / register member (duplicate check + insert) | `HashMap` + `ArrayList` | **O(1)** average |
| Search by `Book ID` | `HashMap<String, Book>` | **O(1)** average |
| Search by `Title` (substring match) | `ArrayList<Book>` linear scan | **O(n)** |
| Display available books | `ArrayList<Book>` filtered iteration | **O(n)** |
| Issue book (check book + member + record) | `HashMap` lookups + `ArrayList.add` | **O(1)** average |
| Return book (find record + remove) | `HashMap` lookup + `ArrayList.remove` | **O(m)** where *m* = active issued books |
| Display currently issued books | `ArrayList<IssuedRecord>` + `HashMap` join for titles/names | **O(m)** |

---

## 3. Consistency Invariant
Whenever a `Book`, `Member`, or `IssuedRecord` is added or removed, `Library` updates **both** the `ArrayList` and its corresponding `HashMap` inside the same synchronized/single method so the two structures never drift out of sync. All keys stored in `HashMap` are normalized (`id.trim().toUpperCase(Locale.ROOT)`).
