# File Format Specification

All persistent data files live under `data/` using **UTF-8** encoding and **pipe (`|`)** as the field delimiter. Blank lines and lines starting with `#` (comments) are ignored when reading.

---

## 1. `data/books.txt`

### Grammar (5 fields per line)
```text
<bookId>|<title>|<author>|<publisher>|<available>
```

| Field | Type | Constraints | Example |
|-------|------|-------------|---------|
| `bookId` | String | Non-empty, unique, uppercase normalized (e.g., `B001`), no `\|` | `B001` |
| `title` | String | Non-empty, no `\|` | `Effective Java` |
| `author` | String | Non-empty, no `\|` | `Joshua Bloch` |
| `publisher` | String | Non-empty, no `\|` | `Addison-Wesley` |
| `available` | Boolean | `true` or `false` | `true` |

### Sample Lines
```text
B001|Effective Java|Joshua Bloch|Addison-Wesley|true
B002|Clean Code|Robert C. Martin|Prentice Hall|false
B003|Head First Java|Kathy Sierra & Bert Bates|O'Reilly Media|true
```

---

## 2. `data/members.txt`

### Grammar (3 fields per line)
```text
<memberId>|<name>|<contactDetails>
```

| Field | Type | Constraints | Example |
|-------|------|-------------|---------|
| `memberId` | String | Non-empty, unique, uppercase normalized (e.g., `M001`), no `\|` | `M001` |
| `name` | String | Non-empty, no `\|` | `Aarav Sharma` |
| `contactDetails` | String | Non-empty (phone/email), no `\|` | `9876543210` |

### Sample Lines
```text
M001|Aarav Sharma|9876543210
M002|Priya Verma|priya.verma@example.com
```

---

## 3. `data/issued.txt`

### Grammar (4 fields per line)
```text
<bookId>|<memberId>|<issueDate>|<dueDate>
```

| Field | Type | Constraints | Example |
|-------|------|-------------|---------|
| `bookId` | String | Must exist in `books.txt` | `B002` |
| `memberId` | String | Must exist in `members.txt` | `M001` |
| `issueDate` | ISO Date | `YYYY-MM-DD` (`LocalDate`) | `2026-11-25` |
| `dueDate` | ISO Date | `YYYY-MM-DD` (`LocalDate`), `>= issueDate` | `2026-12-09` |

### Sample Lines
```text
B002|M001|2026-11-25|2026-12-09
```

---

## 4. Parsing & Reconciliation Rules
1. Split each non-empty, non-comment line using `line.split("\\|", -1)` and trim each token.
2. Verify exact token count (`5` for books, `3` for members, `4` for issued records). Malformed lines are skipped with a console warning rather than aborting startup.
3. On startup after loading all three files, `Library.reconcileState()` verifies:
   - Every `IssuedRecord` references an existing `Book` and `Member`.
   - Any `Book` present in `issued.txt` has `available` forced to `false` to prevent desynchronization.
4. Delimiter `|` is blocked by `InputValidator.validateNoDelimiter(...)` during user input.
